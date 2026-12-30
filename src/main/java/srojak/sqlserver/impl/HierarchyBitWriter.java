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

import java.io.ByteArrayOutputStream;

/**
 * @author Stephen Rojak
 *
 */
public class HierarchyBitWriter {
    private final ByteArrayOutputStream _baos;
    private int _byteCurrent = 0;
    private int _bitCount = 0;
    
    public HierarchyBitWriter() {
    	_baos = new ByteArrayOutputStream();
    	_byteCurrent = 0;
    	_bitCount = 0;
    }

    void writeBits(long value, int count) {
        for (int i = count - 1; i >= 0; i--) {
            int bit = (int) ((value >> i) & 1L);
            _byteCurrent = (_byteCurrent << 1) | bit;
            _bitCount++;
            if (_bitCount == 8) {
                _baos.write(_byteCurrent);
                _byteCurrent = 0;
                _bitCount = 0;
            }
        }
    }

    byte[] toByteArray() {
        if (_bitCount > 0) {
            // Pad remaining bits on the right with zeros
            _byteCurrent <<= (8 - _bitCount);
            _baos.write(_byteCurrent);
        }
        return _baos.toByteArray();
    }
}
