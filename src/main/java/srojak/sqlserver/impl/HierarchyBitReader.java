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

/**
 * @author Stephen Rojak
 *
 */
public class HierarchyBitReader {
    private final byte[] _data;
    private int _bitPos;

    public HierarchyBitReader(byte[] data) {
        _data = data;
        _bitPos = 0;
    }

    public int remainingBits() {
        return (_data.length * 8) - _bitPos;
    }

    public boolean hasEnoughBitsForNextLevel() {
        // Minimum valid level is 2 prefix bits + 2 value bits + 1 delimiter = 5 bits
        return remainingBits() >= 5;
    }

    public long peekBits(int count) {
        long result = 0;
        for (int i = 0; i < count; i++) {
            int pos = _bitPos + i;
            int bit = (_data[pos / 8] >> (7 - (pos % 8))) & 1;
            result = (result << 1) | bit;
        }
        return result;
    }

    public long readBits(int count) {
        long val = peekBits(count);
        _bitPos += count;
        return val;
    }

    public void skipBits(int count) {
        _bitPos += count;
    }
}
