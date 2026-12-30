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
package srojak.mantle.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Objects;

import srojak.core.observe.ObservedActivity;
import srojak.core.result.XResult;
import srojak.core.result.XResultStatusCarrier;

/**
 * @author Stephen Rojak
 *
 */
public class FileChecksumReader {
	private final MessageDigest _digest;
	
	public FileChecksumReader(String strAlgorithm) {
		Objects.requireNonNull(strAlgorithm, "strAlgorithm");
		if (strAlgorithm.isBlank()) {
			throw new IllegalArgumentException("strAlgorithm is blank");
		}
		try {
			_digest = MessageDigest.getInstance(strAlgorithm);
		} catch (NoSuchAlgorithmException exc) {
			throw new IllegalArgumentException(strAlgorithm, exc);
		}
	}
	
	public XResult read(Path pathFile) {
		Objects.requireNonNull(pathFile, "pathFile");
		XResultStatusCarrier result = new XResultStatusCarrier(ObservedActivity.READ_FROM_FILE);
		_digest.reset();
		try (InputStream istream = Files.newInputStream(pathFile)) {
			DigestInputStream distream = new DigestInputStream(istream, _digest);
			distream.transferTo(OutputStream.nullOutputStream());
			result.setValid();
		} catch (IOException exc) {
			result.caughtException(exc);
		}
		return result;
	}
	
	public String getChecksum() {
		byte[] bytes = _digest.digest();
		return HexFormat.of().formatHex(bytes);
	}
}
