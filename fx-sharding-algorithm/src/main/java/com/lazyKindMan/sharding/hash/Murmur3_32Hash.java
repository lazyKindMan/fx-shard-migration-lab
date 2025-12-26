package com.lazyKindMan.sharding.hash;

import java.nio.charset.StandardCharsets;

public class Murmur3_32Hash {
    private Murmur3_32Hash() { }
    /**
     * MurmurHash3 x86 32-bit
     * @param data bytes
     * @param seed seed （default 0)
     * @return signed int hash
     */
    public static int hash32(byte[] data, int seed) {
        final int c1 = 0xcc9e2d51;
        final int c2 = 0x1b873593;

        int h1 = seed;
        int len = data.length;
        // round down to 4 byte block
        int roundedEnd = len & 0xfffffffc;

        for (int i = 0; i < roundedEnd; i += 4) {
            int k1 = (data[i] & 0xff)
                    | ((data[i + 1] & 0xff) << 8)
                    | ((data[i + 2] & 0xff) << 16)
                    | ((data[i + 3] & 0xff) << 24);

            k1 *= c1;
            k1 = Integer.rotateLeft(k1, 15);
            k1 *= c2;

            h1 ^= k1;
            h1 = Integer.rotateLeft(h1, 13);
            h1 = h1 * 5 + 0xe6546b64;
        }

        int k1 = 0;
        int tail = len & 0x03;
        if (tail == 3) {
            k1 ^= (data[roundedEnd + 2] & 0xff) << 16;
        }
        if (tail >= 2) {
            k1 ^= (data[roundedEnd + 1] & 0xff) << 8;
        }
        if (tail >= 1) {
            k1 ^= (data[roundedEnd] & 0xff);
            k1 *= c1;
            k1 = Integer.rotateLeft(k1, 15);
            k1 *= c2;
            h1 ^= k1;
        }

        // fmix
        h1 ^= len;
        h1 ^= (h1 >>> 16);
        h1 *= 0x85ebca6b;
        h1 ^= (h1 >>> 13);
        h1 *= 0xc2b2ae35;
        h1 ^= (h1 >>> 16);

        return h1;
    }

    public static int hash32(String s, int seed) {
        if (s == null) {
            return 0;
        }
        return hash32(s.getBytes(StandardCharsets.UTF_8), seed);
    }

    /** convert to non-positive（Attention：Integer.MIN_VALUE 取绝对值仍为负，所以用 & 0x7fffffff） */
    public static int toPositive(int hash) {
        return hash & 0x7fffffff;
    }
}
