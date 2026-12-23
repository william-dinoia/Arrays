package edu.marywood.util;

import java.util.HashSet;
import java.util.Set;
import jdk.incubator.vector.ByteVector;
import jdk.incubator.vector.DoubleVector;
import jdk.incubator.vector.FloatVector;
import jdk.incubator.vector.IntVector;
import jdk.incubator.vector.LongVector;
import jdk.incubator.vector.ShortVector;

/**
 * Defines {@link Arrays}.
 *
 * @author William DiNoia
 */
public final class Arrays {
    private static final int PRIME = 31;

    private Arrays() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    /**
     * Tests the deep equality of two {@link Object}{@code []}.
     *
     * @param objectArrayA {@link Object}{@code []}
     * @param objectArrayB {@link Object}{@code []}
     * @return {@code boolean}
     */
    public static boolean deepEquals(Object[] objectArrayA, Object[] objectArrayB) {
        return Arrays.deepEquals(objectArrayA, objectArrayB, new HashSet<Object[]>());
    }

    private static boolean deepEquals(
            Object[] objectArrayA, Object[] objectArrayB, Set<Object[]> objectArraySet) {
        if (objectArrayA == objectArrayB) {
            return true;
        } else if (objectArrayA == null || objectArrayB == null) {
            return false;
        } else if (objectArrayA.length == objectArrayB.length) {
            objectArraySet.add(objectArrayA);
            for (int index = 0; index < objectArrayA.length; index += 1) {
                if (!Arrays.deepEquals(objectArrayA[index], objectArrayB[index], objectArraySet)) {
                    return false;
                }
            }
            return true;
        } else {
            return false;
        }
    }

    private static boolean deepEquals(Object objectA, Object objectB, Set<Object[]> objectArraySet)
            throws IllegalArgumentException {
        return switch (objectA) {
            case Object[] objectArray -> {
                if (objectArraySet.contains(objectArray)) {
                    throw new IllegalArgumentException();
                } else if (objectB instanceof Object[]) {
                    yield Arrays.deepEquals(objectArray, (Object[]) objectB, objectArraySet);
                } else {
                    yield false;
                }
            }
            case boolean[] booleanArray -> {
                if (objectB instanceof boolean[]) {
                    yield Arrays.equals(booleanArray, (boolean[]) objectB);
                } else {
                    yield false;
                }
            }
            case byte[] byteArray -> {
                if (objectB instanceof byte[]) {
                    yield Arrays.equals(byteArray, (byte[]) objectB);
                } else {
                    yield false;
                }
            }
            case char[] charArray -> {
                if (objectB instanceof char[]) {
                    yield Arrays.equals(charArray, (char[]) objectB);
                } else {
                    yield false;
                }
            }
            case double[] doubleArray -> {
                if (objectB instanceof double[]) {
                    yield Arrays.equals(doubleArray, (double[]) objectB);
                } else {
                    yield false;
                }
            }
            case float[] floatArray -> {
                if (objectB instanceof float[]) {
                    yield Arrays.equals(floatArray, (float[]) objectB);
                } else {
                    yield false;
                }
            }
            case int[] intArray -> {
                if (objectB instanceof int[]) {
                    yield Arrays.equals(intArray, (int[]) objectB);
                } else {
                    yield false;
                }
            }
            case long[] longArray -> {
                if (objectB instanceof long[]) {
                    yield Arrays.equals(longArray, (long[]) objectB);
                } else {
                    yield false;
                }
            }
            case null -> {
                if (objectB == null) {
                    yield true;
                } else {
                    yield false;
                }
            }
            case short[] shortArray -> {
                if (objectB instanceof short[]) {
                    yield Arrays.equals(shortArray, (short[]) objectB);
                } else {
                    yield false;
                }
            }
            default -> objectA.equals(objectB);
        };
    }

    /**
     * Gets the deep hash code of an {@link Object}{@code []}.
     *
     * @param objectArray {@link Object}{@code []}
     * @return {@code int}
     */
    public static int deepHashCode(Object[] objectArray) {
        return Arrays.deepHashCode(objectArray, new HashSet<Object[]>());
    }

    private static int deepHashCode(Object[] objectArray, Set<Object[]> objectArraySet) {
        if (objectArray == null) {
            return 0;
        } else {
            objectArraySet.add(objectArray);
            int hashCode = 1;
            for (Object element : objectArray) {
                if (element == null) {
                    hashCode = PRIME * hashCode;
                } else {
                    hashCode = PRIME * hashCode + Arrays.deepHashCode(element, objectArraySet);
                }
            }
            return hashCode;
        }
    }

    private static int deepHashCode(Object object, Set<Object[]> objectArraySet)
            throws IllegalArgumentException {
        return switch (object) {
            case Object[] objectArray -> {
                if (objectArraySet.contains(objectArray)) {
                    throw new IllegalArgumentException();
                } else {
                    yield Arrays.deepHashCode(objectArray, objectArraySet);
                }
            }
            case boolean[] booleanArray -> Arrays.hashCode(booleanArray);
            case byte[] byteArray -> Arrays.hashCode(byteArray);
            case char[] charArray -> Arrays.hashCode(charArray);
            case double[] doubleArray -> Arrays.hashCode(doubleArray);
            case float[] floatArray -> Arrays.hashCode(floatArray);
            case int[] intArray -> Arrays.hashCode(intArray);
            case long[] longArray -> Arrays.hashCode(longArray);
            case null -> 0;
            case short[] shortArray -> Arrays.hashCode(shortArray);
            default -> object.hashCode();
        };
    }

    /**
     * Converts an {@link Object}{@code []} to a deep {@link String} representation.
     *
     * @param objectArray {@link Object}{@code []}
     * @return {@link String}
     */
    public static String deepToString(Object[] objectArray) {
        return Arrays.deepToString(objectArray, new HashSet<Object[]>());
    }

    private static String deepToString(Object[] objectArray, Set<Object[]> objectArraySet) {
        if (objectArray == null) {
            return "null";
        } else if (objectArray.length == 0) {
            return "[]";
        } else {
            objectArraySet.add(objectArray);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('[');
            stringBuilder.append(Arrays.deepToString(objectArray[0], objectArraySet));
            for (int index = 1; index < objectArray.length; index += 1) {
                stringBuilder.append(", ");
                stringBuilder.append(Arrays.deepToString(objectArray[index], objectArraySet));
            }
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    private static String deepToString(Object object, Set<Object[]> objectArraySet) {
        return switch (object) {
            case Object[] objectArray -> {
                if (objectArraySet.contains(objectArray)) {
                    yield "[...]";
                } else {
                    yield Arrays.deepToString(objectArray, objectArraySet);
                }
            }
            case boolean[] booleanArray -> Arrays.toString(booleanArray);
            case byte[] byteArray -> Arrays.toString(byteArray);
            case char[] charArray -> Arrays.toString(charArray);
            case double[] doubleArray -> Arrays.toString(doubleArray);
            case float[] floatArray -> Arrays.toString(floatArray);
            case int[] intArray -> Arrays.toString(intArray);
            case long[] longArray -> Arrays.toString(longArray);
            case null -> "null";
            case short[] shortArray -> Arrays.toString(shortArray);
            default -> object.toString();
        };
    }

    /**
     * Tests the equality of two {@code Object[]}.
     *
     * @param objectArrayA {@code Object[]}
     * @param objectArrayB {@code Object[]}
     * @return {@code boolean}
     */
    public static boolean equals(Object[] objectArrayA, Object[] objectArrayB) {
        if (objectArrayA == objectArrayB) {
            return true;
        } else if (objectArrayA == null || objectArrayB == null) {
            return false;
        } else if (objectArrayA.length == objectArrayB.length) {
            for (int index = 0; index < objectArrayA.length; index += 1) {
                if (objectArrayA[index] == null) {
                    if (objectArrayB[index] != null) {
                        return false;
                    }
                } else {
                    if (!objectArrayA[index].equals(objectArrayB[index])) {
                        return false;
                    }
                }
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * Tests the equality of two {@code boolean[]}.
     *
     * @param booleanArrayA {@code boolean[]}
     * @param booleanArrayB {@code boolean[]}
     * @return {@code boolean}
     */
    public static boolean equals(boolean[] booleanArrayA, boolean[] booleanArrayB) {
        if (booleanArrayA == booleanArrayB) {
            return true;
        } else if (booleanArrayA == null || booleanArrayB == null) {
            return false;
        } else if (booleanArrayA.length == booleanArrayB.length) {
            int index = 0;
            int remainder = booleanArrayA.length % ByteVector.SPECIES_PREFERRED.length();
            while (index < remainder) {
                if (booleanArrayA[index] != booleanArrayB[index]) {
                    return false;
                }
                index += 1;
            }
            while (index < booleanArrayA.length) {
                ByteVector byteVectorA =
                        ByteVector.fromBooleanArray(
                                ByteVector.SPECIES_PREFERRED, booleanArrayA, index);
                ByteVector byteVectorB =
                        ByteVector.fromBooleanArray(
                                ByteVector.SPECIES_PREFERRED, booleanArrayB, index);
                if (!byteVectorA.eq(byteVectorB).allTrue()) {
                    return false;
                }
                index += ByteVector.SPECIES_PREFERRED.length();
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * Tests the equality of two {@code byte[]}.
     *
     * @param byteArrayA {@code byte[]}
     * @param byteArrayB {@code byte[]}
     * @return {@code boolean}
     */
    public static boolean equals(byte[] byteArrayA, byte[] byteArrayB) {
        if (byteArrayA == byteArrayB) {
            return true;
        } else if (byteArrayA == null || byteArrayB == null) {
            return false;
        } else if (byteArrayA.length == byteArrayB.length) {
            int index = 0;
            int remainder = byteArrayA.length % ByteVector.SPECIES_PREFERRED.length();
            while (index < remainder) {
                if (byteArrayA[index] != byteArrayB[index]) {
                    return false;
                }
                index += 1;
            }
            while (index < byteArrayA.length) {
                ByteVector byteVectorA =
                        ByteVector.fromArray(ByteVector.SPECIES_PREFERRED, byteArrayA, index);
                ByteVector byteVectorB =
                        ByteVector.fromArray(ByteVector.SPECIES_PREFERRED, byteArrayB, index);
                if (!byteVectorA.eq(byteVectorB).allTrue()) {
                    return false;
                }
                index += ByteVector.SPECIES_PREFERRED.length();
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * Tests the equality of two {@code char[]}.
     *
     * @param charArrayA {@code char[]}
     * @param charArrayB {@code char[]}
     * @return {@code boolean}
     */
    public static boolean equals(char[] charArrayA, char[] charArrayB) {
        if (charArrayA == charArrayB) {
            return true;
        } else if (charArrayA == null || charArrayB == null) {
            return false;
        } else if (charArrayA.length == charArrayB.length) {
            int index = 0;
            int remainder = charArrayA.length % ShortVector.SPECIES_PREFERRED.length();
            while (index < remainder) {
                if (charArrayA[index] != charArrayB[index]) {
                    return false;
                }
                index += 1;
            }
            while (index < charArrayA.length) {
                ShortVector shortVectorA =
                        ShortVector.fromCharArray(ShortVector.SPECIES_PREFERRED, charArrayA, index);
                ShortVector shortVectorB =
                        ShortVector.fromCharArray(ShortVector.SPECIES_PREFERRED, charArrayB, index);
                if (!shortVectorA.eq(shortVectorB).allTrue()) {
                    return false;
                }
                index += ShortVector.SPECIES_PREFERRED.length();
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * Tests the equality of two {@code double[]}.
     *
     * @param doubleArrayA {@code double[]}
     * @param doubleArrayB {@code double[]}
     * @return {@code boolean}
     */
    public static boolean equals(double[] doubleArrayA, double[] doubleArrayB) {
        if (doubleArrayA == doubleArrayB) {
            return true;
        } else if (doubleArrayA == null || doubleArrayB == null) {
            return false;
        } else if (doubleArrayA.length == doubleArrayB.length) {
            int index = 0;
            int remainder = doubleArrayA.length % DoubleVector.SPECIES_PREFERRED.length();
            while (index < remainder) {
                if (doubleArrayA[index] != doubleArrayB[index]) {
                    return false;
                }
                index += 1;
            }
            while (index < doubleArrayA.length) {
                DoubleVector doubleVectorA =
                        DoubleVector.fromArray(DoubleVector.SPECIES_PREFERRED, doubleArrayA, index);
                DoubleVector doubleVectorB =
                        DoubleVector.fromArray(DoubleVector.SPECIES_PREFERRED, doubleArrayB, index);
                if (!doubleVectorA.eq(doubleVectorB).allTrue()) {
                    return false;
                }
                index += DoubleVector.SPECIES_PREFERRED.length();
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * Tests the equality of two {@code float[]}.
     *
     * @param floatArrayA {@code float[]}
     * @param floatArrayB {@code float[]}
     * @return {@code boolean}
     */
    public static boolean equals(float[] floatArrayA, float[] floatArrayB) {
        if (floatArrayA == floatArrayB) {
            return true;
        } else if (floatArrayA == null || floatArrayB == null) {
            return false;
        } else if (floatArrayA.length == floatArrayB.length) {
            int index = 0;
            int remainder = floatArrayA.length % FloatVector.SPECIES_PREFERRED.length();
            while (index < remainder) {
                if (floatArrayA[index] != floatArrayB[index]) {
                    return false;
                }
                index += 1;
            }
            while (index < floatArrayA.length) {
                FloatVector floatVectorA =
                        FloatVector.fromArray(FloatVector.SPECIES_PREFERRED, floatArrayA, index);
                FloatVector floatVectorB =
                        FloatVector.fromArray(FloatVector.SPECIES_PREFERRED, floatArrayB, index);
                if (!floatVectorA.eq(floatVectorB).allTrue()) {
                    return false;
                }
                index += FloatVector.SPECIES_PREFERRED.length();
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * Tests the equality of two {@code int[]}.
     *
     * @param intArrayA {@code int[]}
     * @param intArrayB {@code int[]}
     * @return {@code boolean}
     */
    public static boolean equals(int[] intArrayA, int[] intArrayB) {
        if (intArrayA == intArrayB) {
            return true;
        } else if (intArrayA == null || intArrayB == null) {
            return false;
        } else if (intArrayA.length == intArrayB.length) {
            int index = 0;
            int remainder = intArrayA.length % IntVector.SPECIES_PREFERRED.length();
            while (index < remainder) {
                if (intArrayA[index] != intArrayB[index]) {
                    return false;
                }
                index += 1;
            }
            while (index < intArrayA.length) {
                IntVector intVectorA =
                        IntVector.fromArray(IntVector.SPECIES_PREFERRED, intArrayA, index);
                IntVector intVectorB =
                        IntVector.fromArray(IntVector.SPECIES_PREFERRED, intArrayB, index);
                if (!intVectorA.eq(intVectorB).allTrue()) {
                    return false;
                }
                index += IntVector.SPECIES_PREFERRED.length();
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * Tests the equality of two {@code long[]}.
     *
     * @param longArrayA {@code long[]}
     * @param longArrayB {@code long[]}
     * @return {@code boolean}
     */
    public static boolean equals(long[] longArrayA, long[] longArrayB) {
        if (longArrayA == longArrayB) {
            return true;
        } else if (longArrayA == null || longArrayB == null) {
            return false;
        } else if (longArrayA.length == longArrayB.length) {
            int index = 0;
            int remainder = longArrayA.length % LongVector.SPECIES_PREFERRED.length();
            while (index < remainder) {
                if (longArrayA[index] != longArrayB[index]) {
                    return false;
                }
                index += 1;
            }
            while (index < longArrayA.length) {
                LongVector longVectorA =
                        LongVector.fromArray(LongVector.SPECIES_PREFERRED, longArrayA, index);
                LongVector longVectorB =
                        LongVector.fromArray(LongVector.SPECIES_PREFERRED, longArrayB, index);
                if (!longVectorA.eq(longVectorB).allTrue()) {
                    return false;
                }
                index += LongVector.SPECIES_PREFERRED.length();
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * Tests the equality of two {@code short[]}.
     *
     * @param shortArrayA {@code short[]}
     * @param shortArrayB {@code short[]}
     * @return {@code boolean}
     */
    public static boolean equals(short[] shortArrayA, short[] shortArrayB) {
        if (shortArrayA == shortArrayB) {
            return true;
        } else if (shortArrayA == null || shortArrayB == null) {
            return false;
        } else if (shortArrayA.length == shortArrayB.length) {
            int index = 0;
            int remainder = shortArrayA.length % ShortVector.SPECIES_PREFERRED.length();
            while (index < remainder) {
                if (shortArrayA[index] != shortArrayB[index]) {
                    return false;
                }
                index += 1;
            }
            while (index < shortArrayA.length) {
                ShortVector shortVectorA =
                        ShortVector.fromArray(ShortVector.SPECIES_PREFERRED, shortArrayA, index);
                ShortVector shortVectorB =
                        ShortVector.fromArray(ShortVector.SPECIES_PREFERRED, shortArrayB, index);
                if (!shortVectorA.eq(shortVectorB).allTrue()) {
                    return false;
                }
                index += ShortVector.SPECIES_PREFERRED.length();
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * Gets the hash code of an {@code Object[]}.
     *
     * @param objectArray {@code Object[]}
     * @return {@code int}
     */
    public static int hashCode(Object[] objectArray) {
        if (objectArray == null) {
            return 0;
        } else {
            int hashCode = 1;
            for (Object element : objectArray) {
                if (element == null) {
                    hashCode = PRIME * hashCode;
                } else {
                    hashCode = PRIME * hashCode + element.hashCode();
                }
            }
            return hashCode;
        }
    }

    /**
     * Gets the hash code of a {@code boolean[]}.
     *
     * @param booleanArray {@code boolean[]}
     * @return {@code int}
     */
    public static int hashCode(boolean[] booleanArray) {
        if (booleanArray == null) {
            return 0;
        } else if (booleanArray.length == 0) {
            return 1;
        } else {
            int hashCode = 1;
            int index = 0;
            switch (booleanArray.length % 4) {
                case 0:
                    hashCode = PRIME * hashCode + (booleanArray[index++] ? 1231 : 1237);
                case 3:
                    hashCode = PRIME * hashCode + (booleanArray[index++] ? 1231 : 1237);
                case 2:
                    hashCode = PRIME * hashCode + (booleanArray[index++] ? 1231 : 1237);
                case 1:
                    hashCode = PRIME * hashCode + (booleanArray[index++] ? 1231 : 1237);
                default:
                    break;
            }
            while (index < booleanArray.length) {
                hashCode =
                        PRIME * PRIME * PRIME * PRIME * hashCode
                                + PRIME * PRIME * PRIME * (booleanArray[index++] ? 1231 : 1237)
                                + PRIME * PRIME * (booleanArray[index++] ? 1231 : 1237)
                                + PRIME * (booleanArray[index++] ? 1231 : 1237)
                                + (booleanArray[index++] ? 1231 : 1237);
            }
            return hashCode;
        }
    }

    /**
     * Gets the hash code of a {@code byte[]}.
     *
     * @param byteArray {@code byte[]}
     * @return {@code int}
     */
    public static int hashCode(byte[] byteArray) {
        if (byteArray == null) {
            return 0;
        } else if (byteArray.length == 0) {
            return 1;
        } else {
            int hashCode = 1;
            int index = 0;
            switch (byteArray.length % 4) {
                case 0:
                    hashCode = PRIME * hashCode + (int) byteArray[index++];
                case 3:
                    hashCode = PRIME * hashCode + (int) byteArray[index++];
                case 2:
                    hashCode = PRIME * hashCode + (int) byteArray[index++];
                case 1:
                    hashCode = PRIME * hashCode + (int) byteArray[index++];
                default:
                    break;
            }
            while (index < byteArray.length) {
                hashCode =
                        PRIME * PRIME * PRIME * PRIME * hashCode
                                + PRIME * PRIME * PRIME * (int) byteArray[index++]
                                + PRIME * PRIME * (int) byteArray[index++]
                                + PRIME * (int) byteArray[index++]
                                + (int) byteArray[index++];
            }
            return hashCode;
        }
    }

    /**
     * Gets the hash code of a {@code char[]}.
     *
     * @param charArray {@code char[]}
     * @return {@code int}
     */
    public static int hashCode(char[] charArray) {
        if (charArray == null) {
            return 0;
        } else if (charArray.length == 0) {
            return 1;
        } else {
            int hashCode = 1;
            int index = 0;
            switch (charArray.length % 4) {
                case 0:
                    hashCode = PRIME * hashCode + (int) charArray[index++];
                case 3:
                    hashCode = PRIME * hashCode + (int) charArray[index++];
                case 2:
                    hashCode = PRIME * hashCode + (int) charArray[index++];
                case 1:
                    hashCode = PRIME * hashCode + (int) charArray[index++];
                default:
                    break;
            }
            while (index < charArray.length) {
                hashCode =
                        PRIME * PRIME * PRIME * PRIME * hashCode
                                + PRIME * PRIME * PRIME * (int) charArray[index++]
                                + PRIME * PRIME * (int) charArray[index++]
                                + PRIME * (int) charArray[index++]
                                + (int) charArray[index++];
            }
            return hashCode;
        }
    }

    /**
     * Gets the hash code of a {@code double[]}.
     *
     * @param doubleArray {@code double[]}
     * @return {@code int}
     */
    public static int hashCode(double[] doubleArray) {
        if (doubleArray == null) {
            return 0;
        } else {
            int hashCode = 1;
            int index = 0;
            long value = 0;
            while (index < doubleArray.length) {
                switch ((doubleArray.length - index) % 8) {
                    case 0:
                        value = Double.doubleToLongBits(doubleArray[index++]);
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 7:
                        value = Double.doubleToLongBits(doubleArray[index++]);
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 6:
                        value = Double.doubleToLongBits(doubleArray[index++]);
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 5:
                        value = Double.doubleToLongBits(doubleArray[index++]);
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 4:
                        value = Double.doubleToLongBits(doubleArray[index++]);
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 3:
                        value = Double.doubleToLongBits(doubleArray[index++]);
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 2:
                        value = Double.doubleToLongBits(doubleArray[index++]);
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 1:
                        value = Double.doubleToLongBits(doubleArray[index++]);
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    default:
                        break;
                }
            }
            return hashCode;
        }
    }

    /**
     * Gets the hash code of a {@code float[]}.
     *
     * @param floatArray {@code float[]}
     * @return {@code int}
     */
    public static int hashCode(float[] floatArray) {
        if (floatArray == null) {
            return 0;
        } else {
            int hashCode = 1;
            int index = 0;
            while (index < floatArray.length) {
                switch ((floatArray.length - index) % 8) {
                    case 0:
                        hashCode = PRIME * hashCode + Float.floatToIntBits(floatArray[index++]);
                    case 7:
                        hashCode = PRIME * hashCode + Float.floatToIntBits(floatArray[index++]);
                    case 6:
                        hashCode = PRIME * hashCode + Float.floatToIntBits(floatArray[index++]);
                    case 5:
                        hashCode = PRIME * hashCode + Float.floatToIntBits(floatArray[index++]);
                    case 4:
                        hashCode = PRIME * hashCode + Float.floatToIntBits(floatArray[index++]);
                    case 3:
                        hashCode = PRIME * hashCode + Float.floatToIntBits(floatArray[index++]);
                    case 2:
                        hashCode = PRIME * hashCode + Float.floatToIntBits(floatArray[index++]);
                    case 1:
                        hashCode = PRIME * hashCode + Float.floatToIntBits(floatArray[index++]);
                    default:
                        break;
                }
            }
            return hashCode;
        }
    }

    /**
     * Gets the hash code of a {@code int[]}.
     *
     * @param intArray {@code int[]}
     * @return {@code int}
     */
    public static int hashCode(int[] intArray) {
        if (intArray == null) {
            return 0;
        } else if (intArray.length == 0) {
            return 1;
        } else {
            int hashCode = 1;
            int index = 0;
            switch (intArray.length % 4) {
                case 0:
                    hashCode = PRIME * hashCode + intArray[index++];
                case 3:
                    hashCode = PRIME * hashCode + intArray[index++];
                case 2:
                    hashCode = PRIME * hashCode + intArray[index++];
                case 1:
                    hashCode = PRIME * hashCode + intArray[index++];
                default:
                    break;
            }
            while (index < intArray.length) {
                hashCode =
                        PRIME * PRIME * PRIME * PRIME * hashCode
                                + PRIME * PRIME * PRIME * intArray[index++]
                                + PRIME * PRIME * intArray[index++]
                                + PRIME * intArray[index++]
                                + intArray[index++];
            }
            return hashCode;
        }
    }

    /**
     * Gets the hash code of a {@code long[]}.
     *
     * @param longArray {@code long[]}
     * @return {@code int}
     */
    public static int hashCode(long[] longArray) {
        if (longArray == null) {
            return 0;
        } else {
            int hashCode = 1;
            int index = 0;
            long value = 0;
            while (index < longArray.length) {
                switch ((longArray.length - index) % 8) {
                    case 0:
                        value = longArray[index++];
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 7:
                        value = longArray[index++];
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 6:
                        value = longArray[index++];
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 5:
                        value = longArray[index++];
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 4:
                        value = longArray[index++];
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 3:
                        value = longArray[index++];
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 2:
                        value = longArray[index++];
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    case 1:
                        value = longArray[index++];
                        hashCode = PRIME * hashCode + (int) (value ^ (value >>> 32));
                    default:
                        break;
                }
            }
            return hashCode;
        }
    }

    /**
     * Gets the hash code of a {@code short[]}.
     *
     * @param shortArray {@code short[]}
     * @return {@code int}
     */
    public static int hashCode(short[] shortArray) {
        if (shortArray == null) {
            return 0;
        } else if (shortArray.length == 0) {
            return 1;
        } else {
            int hashCode = 1;
            int index = 0;
            switch (shortArray.length % 4) {
                case 0:
                    hashCode = PRIME * hashCode + Short.hashCode(shortArray[index++]);
                case 3:
                    hashCode = PRIME * hashCode + Short.hashCode(shortArray[index++]);
                case 2:
                    hashCode = PRIME * hashCode + Short.hashCode(shortArray[index++]);
                case 1:
                    hashCode = PRIME * hashCode + Short.hashCode(shortArray[index++]);
                default:
                    break;
            }
            while (index < shortArray.length) {
                hashCode =
                        PRIME * PRIME * PRIME * PRIME * hashCode
                                + PRIME * PRIME * PRIME * Short.hashCode(shortArray[index++])
                                + PRIME * PRIME * Short.hashCode(shortArray[index++])
                                + PRIME * Short.hashCode(shortArray[index++])
                                + Short.hashCode(shortArray[index++]);
            }
            return hashCode;
        }
    }

    /**
     * Converts an {@link Object}{@code []} to a {@link String} representation.
     *
     * @param objectArray {@link Object}{@code []}
     * @return {@link String}
     */
    public static String toString(Object[] objectArray) {
        if (objectArray == null) {
            return "null";
        } else if (objectArray.length == 0) {
            return "[]";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('[');
            stringBuilder.append(objectArray[0]);
            for (int index = 1; index < objectArray.length; index += 1) {
                stringBuilder.append(", ");
                stringBuilder.append(objectArray[index]);
            }
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    /**
     * Converts a {@code boolean[]} to a {@link String} representation.
     *
     * @param booleanArray {@code boolean[]}
     * @return {@link String}
     */
    public static String toString(boolean[] booleanArray) {
        if (booleanArray == null) {
            return "null";
        } else if (booleanArray.length == 0) {
            return "[]";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('[');
            stringBuilder.append(booleanArray[0]);
            for (int index = 1; index < booleanArray.length; index += 1) {
                stringBuilder.append(", ");
                stringBuilder.append(booleanArray[index]);
            }
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    /**
     * Converts a {@code byte[]} to a {@link String} representation.
     *
     * @param byteArray {@code byte[]}
     * @return {@link String}
     */
    public static String toString(byte[] byteArray) {
        if (byteArray == null) {
            return "null";
        } else if (byteArray.length == 0) {
            return "[]";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('[');
            stringBuilder.append(byteArray[0]);
            for (int index = 1; index < byteArray.length; index += 1) {
                stringBuilder.append(", ");
                stringBuilder.append(byteArray[index]);
            }
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    /**
     * Converts a {@code char[]} to a {@link String} representation.
     *
     * @param charArray {@code char[]}
     * @return {@link String}
     */
    public static String toString(char[] charArray) {
        if (charArray == null) {
            return "null";
        } else if (charArray.length == 0) {
            return "[]";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('[');
            stringBuilder.append(charArray[0]);
            for (int index = 1; index < charArray.length; index += 1) {
                stringBuilder.append(", ");
                stringBuilder.append(charArray[index]);
            }
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    /**
     * Converts a {@code double[]} to a {@link String} representation.
     *
     * @param doubleArray {@code double[]}
     * @return {@link String}
     */
    public static String toString(double[] doubleArray) {
        if (doubleArray == null) {
            return "null";
        } else if (doubleArray.length == 0) {
            return "[]";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('[');
            stringBuilder.append(doubleArray[0]);
            for (int index = 1; index < doubleArray.length; index += 1) {
                stringBuilder.append(", ");
                stringBuilder.append(doubleArray[index]);
            }
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    /**
     * Converts a {@code float[]} to a {@link String} representation.
     *
     * @param floatArray {@code float[]}
     * @return {@link String}
     */
    public static String toString(float[] floatArray) {
        if (floatArray == null) {
            return "null";
        } else if (floatArray.length == 0) {
            return "[]";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('[');
            stringBuilder.append(floatArray[0]);
            for (int index = 1; index < floatArray.length; index += 1) {
                stringBuilder.append(", ");
                stringBuilder.append(floatArray[index]);
            }
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    /**
     * Converts a {@code int[]} to a {@link String} representation.
     *
     * @param intArray {@code int[]}
     * @return {@link String}
     */
    public static String toString(int[] intArray) {
        if (intArray == null) {
            return "null";
        } else if (intArray.length == 0) {
            return "[]";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('[');
            stringBuilder.append(intArray[0]);
            for (int index = 1; index < intArray.length; index += 1) {
                stringBuilder.append(", ");
                stringBuilder.append(intArray[index]);
            }
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    /**
     * Converts a {@code long[]} to a {@link String} representation.
     *
     * @param longArray {@code long[]}
     * @return {@link String}
     */
    public static String toString(long[] longArray) {
        if (longArray == null) {
            return "null";
        } else if (longArray.length == 0) {
            return "[]";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('[');
            stringBuilder.append(longArray[0]);
            for (int index = 1; index < longArray.length; index += 1) {
                stringBuilder.append(", ");
                stringBuilder.append(longArray[index]);
            }
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    /**
     * Converts a {@code short[]} to a {@link String} representation.
     *
     * @param shortArray {@code short[]}
     * @return {@link String}
     */
    public static String toString(short[] shortArray) {
        if (shortArray == null) {
            return "null";
        } else if (shortArray.length == 0) {
            return "[]";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('[');
            stringBuilder.append(shortArray[0]);
            for (int index = 1; index < shortArray.length; index += 1) {
                stringBuilder.append(", ");
                stringBuilder.append(shortArray[index]);
            }
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }
}
