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
package srojak.core.impl;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.ServiceLoader;

import srojak.core.excepts.InitializationCheckedException;
import srojak.core.modules.ModuleInitService;
import srojak.core.modules.ModuleName;
import srojak.core.observe.CoreObservers;
import srojak.core.observe.HasReplaceableObservationCollector;
import srojak.core.observe.ObsLevel;
import srojak.core.observe.ObservationCollectorCore;
import srojak.core.observe.ObservedActivity;
import srojak.core.tools.ServiceLoaderMethods;

/**
 * @author Stephen
 *
 */
public class ModuleInitProcessor 
		implements CoreObservers, HasReplaceableObservationCollector {
	private ObservationCollectorCore _collectObs;
	
	private static final ModuleInitRecord _recordInit = new ModuleInitRecord();
	
	public ModuleInitProcessor() {
		_collectObs = OBS_NULL;
	}
	
	@Override
	public ObservationCollectorCore getObservationCollector() {
		return _collectObs;
	}

	@Override
	public void setObservationCollector(ObservationCollectorCore collector) {
		Objects.requireNonNull(collector, "collector");
		_collectObs = collector;
	}
	
	private boolean isRunnable(ModuleInitService service) {
		for (ModuleName nameDepend : service.dependencies()) {
			if (!_recordInit.findInDoneList(nameDepend)) {
				return false;
			}
		}
		return true;
	}
	
	private boolean initializeOneModule(ModuleInitService service) {
		_collectObs.record(ObsLevel.DEBUG, "initializing module " + service.forModule().getName());
		try {
			service.initialize();
		} catch (InitializationCheckedException exc) {
			_collectObs.recordThrowable(ObsLevel.ERROR, ObservedActivity.INIT, exc, false);
			OBS_ERR.record(ObsLevel.ERROR, "initialization failed for module "+ service.forModule().getName());
			return false;
		}
		_recordInit.completed(service.forModule());
		return true;
	}

	public boolean execute() {
		List<ModuleInitService> listBlocked = new LinkedList<ModuleInitService>();
		Iterator<ModuleInitService> iterService 
				= ServiceLoaderMethods.loadAndIterate(ModuleInitService.class, s -> ServiceLoader.load(s));
		while (iterService.hasNext()) {
			ModuleInitService service = iterService.next();
			ModuleName nameModule = service.forModule();
			if (_recordInit.findInDoneList(nameModule)) {
				_collectObs.record(ObsLevel.DEBUG, "initialization for module " + nameModule.getName()
						+ " has already run");
			} else {
				if (service.hasDependencies()) {
					if (!isRunnable(service)) {
						_collectObs.record(ObsLevel.DEBUG2, "module " + nameModule.getName()
								+ " deferred due to dependencies");
						listBlocked.add(service);
						continue;
					}
				}
				if (!initializeOneModule(service)) {
					return false;
				}
			}
		}
		if (!listBlocked.isEmpty()) {
			int nBlocked = 0;
			do {
				nBlocked = listBlocked.size();
				_collectObs.record(ObsLevel.DEBUG, String.valueOf(nBlocked) + " services on the blocked list");
				Iterator<ModuleInitService> iterator = listBlocked.iterator();
				while (iterator.hasNext()) {
					ModuleInitService service = iterator.next();
					if (isRunnable(service)) {
						iterator.remove();
						if (!initializeOneModule(service)) {
							return false;
						}
					}
				}
			} while (!listBlocked.isEmpty() && nBlocked > listBlocked.size());
			if (!listBlocked.isEmpty()) {
				_collectObs.record(ObsLevel.ALERT, "cannot resolve dependencies for " + listBlocked.size() + " modules");
				return false;
			}
		}
		return true;
	}
}
