package com.lazyKindMan.sharding.algorithm;

import com.lazyKindMan.sharding.hash.Murmur3_32Hash;
import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;

import java.util.Collection;
import java.util.List;
import java.util.Properties;

public class DbMurmurShardingAlgorithm implements StandardShardingAlgorithm<String> {
    private int shardingCount = 2;
    private int seed = 0;

    @Override
    public void init(final Properties props) {
        // YAML props: sharding-count / seed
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

        String expected = "ds" + idx;
        if (availableTargetNames.contains(expected)) {
            return expected;
        }

        for (String name : availableTargetNames) {
            if (name.endsWith(String.valueOf(idx))) {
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
        return "DB_MURMUR";
    }

    private int positiveHash(String s) {
        // Math.abs(Integer.MIN_VALUE) is still negative (due to overflow), so use hash & 0x7fffffff to convert it to a non-negative value.
        return (s == null) ? 0 : (s.hashCode() & 0x7fffffff);
    }
}
