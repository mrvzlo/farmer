package com.ave.simplestationsfarmer.blockentity.handlers;

import com.ave.simplestationscore.CoreConfig;
import com.ave.simplestationscore.resources.EnergyResource;

public class OptionalEnergyResource extends EnergyResource {

    public OptionalEnergyResource(int usage) {
        super(CoreConfig.POWER_MAX.get(), usage, CoreConfig.POWER_PER_RED.get());
    }

    @Override()
    public int getRequired() {
        return 0;
    }
}
