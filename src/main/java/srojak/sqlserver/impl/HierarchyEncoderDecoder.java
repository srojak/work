/**
 * Copyright © 2026 Stephen Rojak.
 * 
 * This file is part of the srojak Java portfolio.
 * 
 * The srojak Java portfolio is free software: you can redistribute it and/or modify it
 * under the terms of the GNU General Public License as published by the Free Software Foundation,
 * version 3 of the License.
 * 
 * The srojak Java portfolio is distributed in the hope that it will be useful, 
 * but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 * or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License along with this portfolio.
 * If not, see <https://www.gnu.org/licenses/>.
 */
package srojak.sqlserver.impl;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Stephen Rojak
 *
 */
public class HierarchyEncoderDecoder {
	
	// Decoding rules: { prefixBits, prefixLength, valueBitLength, baseOffset }
    private static final long[][] _decode = {
        {0b000010L, 6, 48, -281479271677952L},
        {0b000011L, 6, 32, -4294967296L},
        {0b000100L, 6, 16, -65536L},
        {0b000101L, 6, 12, -4096L},
        {0b000110L, 6, 10, -1024L},
        {0b000111L, 6,  8, -256L},
        {0b00100L,  5,  6, -64L},
        {0b00101L,  5,  4, -16L},
        {0b00110L,  5,  2, -4L},
        {0b00111L,  5,  0,  0L}, // Special marker / reserved
        {0b01L,     2,  2,  0L},
        {0b100L,    3,  4,  4L},
        {0b101L,    3,  6,  20L},
        {0b1100L,   4,  8,  84L},
        {0b1101L,   4, 10,  340L},
        {0b1110L,   4, 12,  1364L},
        {0b11110L,  5, 16,  5460L},
        {0b111110L, 6, 32,  70996L},
        {0b111111L, 6, 48,  4295038292L}
    };
    
    // Encoding rules: { minInclusive, maxInclusive, prefixBits, prefixLength, valueBitLength }
    private static final long[][] _encode = {
        {-281479271677952L, -4294967297L,    0b000010L, 6, 48},
        {-4294967296L,      -65537L,         0b000011L, 6, 32},
        {-65536L,           -4097L,          0b000100L, 6, 16},
        {-4096L,            -1025L,          0b000101L, 6, 12},
        {-1024L,            -257L,           0b000110L, 6, 10},
        {-256L,             -65L,            0b000111L, 6,  8},
        {-64L,              -17L,            0b00100L,  5,  6},
        {-16L,              -5L,             0b00101L,  5,  4},
        {-4L,               -1L,             0b00110L,  5,  2},
        {0L,                3L,              0b01L,     2,  2},
        {4L,                19L,             0b100L,    3,  4},
        {20L,               83L,             0b101L,    3,  6},
        {84L,               339L,            0b1100L,   4,  8},
        {340L,              1363L,           0b1101L,   4, 10},
        {1364L,             5459L,           0b1110L,   4, 12},
        {5460L,             70995L,          0b11110L,  5, 16},
        {70996L,            4295038291L,     0b111110L, 6, 32},
        {4295038292L,       281479271677951L,0b111111L, 6, 48}
    };

    public static String toPathString(byte[] bytes) {
        if (bytes == null) return null;
        if (bytes.length == 0) return "/";

        HierarchyBitReader reader = new HierarchyBitReader(bytes);
        StringBuilder path = new StringBuilder("/");
        List<Long> currentSegment = new ArrayList<>();

        while (reader.hasEnoughBitsForNextLevel()) {
            long[] pattern = matchPattern(reader);
            if (pattern == null) {
                throw new IllegalArgumentException("Invalid hierarchyid bit prefix");
            }

            int bitLen = (int) pattern[2];
            long offset = pattern[3];
            long rawVal = (bitLen == 0) ? 0 : reader.readBits(bitLen);
            currentSegment.add(rawVal + offset);

            // Read delimiter bit: 1 = end of level ('/'), 0 = fractional sub-level ('.')
            long delimiter = reader.readBits(1);
            if (delimiter == 1) {
                appendSegment(path, currentSegment);
                currentSegment.clear();
            }
        }

        return path.toString();
    }

    private static long[] matchPattern(HierarchyBitReader reader) {
        for (long[] p : _decode) {
            int prefixLen = (int) p[1];
            if (reader.remainingBits() >= prefixLen && reader.peekBits(prefixLen) == p[0]) {
                reader.skipBits(prefixLen);
                return p;
            }
        }
        return null;
    }

    private static void appendSegment(StringBuilder sb, List<Long> parts) {
        for (int i = 0; i < parts.size(); i++) {
            if (i > 0) sb.append('.');
            sb.append(parts.get(i));
        }
        sb.append('/');
    }
  
    public static byte[] fromPathString(String path) {
        if (path == null) {
            return null;
        }
        String trimmed = path.trim();
        if (!trimmed.startsWith("/") || !trimmed.endsWith("/")) {
            throw new IllegalArgumentException("hierarchyid path must start and end with '/': " + path);
        }
        if (trimmed.equals("/")) {
            return new byte[0];
        }

        HierarchyBitWriter writer = new HierarchyBitWriter();
        String inner = trimmed.substring(1, trimmed.length() - 1);
        String[] levels = inner.split("/", -1);

        for (String level : levels) {
            if (level.isEmpty()) {
                throw new IllegalArgumentException("Empty level in hierarchyid path: " + path);
            }
            String[] subLevels = level.split("\\.", -1);
            for (int i = 0; i < subLevels.length; i++) {
                long value = Long.parseLong(subLevels[i]);
                boolean isLastSubLevel = (i == subLevels.length - 1);
                encodeNumber(writer, value, isLastSubLevel ? 1 : 0);
            }
        }

        return writer.toByteArray();
    }

    private static void encodeNumber(HierarchyBitWriter writer, long value, int delimiterBit) {
        for (long[] range : _encode) {
            long min = range[0];
            long max = range[1];
            if (value >= min && value <= max) {
                long prefix = range[2];
                int prefixLen = (int) range[3];
                int valueBitLen = (int) range[4];

                writer.writeBits(prefix, prefixLen);
                writer.writeBits(value - min, valueBitLen);
                writer.writeBits(delimiterBit, 1);
                return;
            }
        }
        throw new IllegalArgumentException("Value out of supported 48-bit hierarchyid range: " + value);
    }
}
