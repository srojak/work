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
package srojak.core.tools;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.ServiceLoader.Provider;

import srojak.core.excepts.KeyNotFoundException;
import srojak.core.functional.ServiceLoaderProvider;

/**
 * @author Stephen
 *
 */
public class ServiceLoaderMethods {
	
	public static <S> S loadAndGetFirst(Class<S> classService, ServiceLoaderProvider<S> provider) {
		Objects.requireNonNull(classService, "classService");
		Objects.requireNonNull(provider, "provider");
		Optional<S> opt = provider.get(classService).stream().map(Provider::get).findFirst();
		if (opt.isEmpty()) {
			throw new KeyNotFoundException(classService.getSimpleName(), "service not found");
		}
		return opt.get();
	}
	
	public static <S> List<S> loadAndGet(Class<S> classService, ServiceLoaderProvider<S> provider) {
		Objects.requireNonNull(classService, "classService");
		Objects.requireNonNull(provider, "provider");
		return provider.get(classService).stream().map(Provider::get).toList();
	}
	
	public static <S> Iterator<S> loadAndIterate(Class<S> classService, ServiceLoaderProvider<S> provider) {
		Objects.requireNonNull(classService, "classService");
		Objects.requireNonNull(provider, "provider");
		return provider.get(classService).iterator();
	}
}
