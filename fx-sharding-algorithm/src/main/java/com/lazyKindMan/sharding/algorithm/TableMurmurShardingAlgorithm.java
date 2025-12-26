package com.lazyKindMan.sharding.algorithm;

import com.lazyKindMan.sharding.hash.Murmur3_32Hash;
import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;

import java.util.Collection;
import java.util.Properties;

public class TableMurmurShardingAlgorithm implements StandardShardingAlgorithm<String> {
    private int shardingCount = 10;
    private int seed = 0;

    @Override
    public void init(Properties props){
        String sc = props.getProperty("sharding-count");
        if (sc != null && !sc.isBlank()) {
            shardingCount = Integer.parseInt(sc);
        }
        String sd = props.getProperty("seed");
        if (sd != null && !sd.isBlank()) {
            seed = Integer.parseInt(sd);
        }
        if (shardingCount <= 0) {
            throw new IllegalArgumentException("sharding-count must be positive");
        }
    }


    @Override
    public String doSharding(Collection<String> availableTargetNames, PreciseShardingValue<String> shardingValue) {
        String key = shardingValue.getValue();
        int h = Murmur3_32Hash.toPositive(Murmur3_32Hash.hash32(key, seed));
        int idx = h % shardingCount;

        // t_fx_order_3
        String expected = shardingValue.getLogicTableName() + "_" + idx;
        if (availableTargetNames.contains(expected)) {
            return expected;
        }
        for (String name : availableTargetNames) {
            if (name.endsWith("_" + idx)) {
                return name;
            }
        }
        return availableTargetNames.iterator().next();
    }

    @Override
    public Collection<String> doSharding(Collection<String> availableTargetNames, RangeShardingValue<String> shardingValue) {
        return availableTargetNames;
    }

    @Override
    public String getType() {
        return "TBL_MURMUR3_32";
    }
}
