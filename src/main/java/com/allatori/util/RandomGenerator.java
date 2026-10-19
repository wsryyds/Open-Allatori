package com.allatori.util;
public abstract class RandomGenerator implements Cloneable {
    public Double gaussianCache;

    public boolean checkCondition() {
        return nextDouble() <= 0.5d;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public double computeValue(double doubleValue, double secondaryDoubleValue) {
        return doubleValue + ((secondaryDoubleValue - doubleValue) * nextDouble());
    }

    public int convertValueToValue(int index) {
        return computeValue(1, index);
    }

    public void processDoubles(double[] secondaryDArr) {
        setSecondIndex(secondaryDArr, secondaryDArr.length);
    }

    public double convertValueToValue(double doubleValue) {
        return nextGaussian() * doubleValue;
    }

    public abstract double nextDouble();

    public boolean checkValue(double doubleValue) {
        return nextDouble() <= doubleValue;
    }

    public double computeValueValue(double doubleValue, double secondaryDoubleValue) {
        return secondaryDoubleValue * Math.pow(nextDouble(), 1.0d / (doubleValue + 1.0d));
    }

    public int computeValue(int index, int secondaryIndex) {
        int alternateIndex = index + ((int) (((double) (secondaryIndex - index)) * nextDouble()));
        int resultIndex = alternateIndex;
        if (alternateIndex > secondaryIndex) {
            resultIndex = secondaryIndex;
        }
        return resultIndex;
    }

    public void setSecondIndex(double[] secondaryDArr, int index) {
        int outputIndex = 0;
        int secondaryIndex = outputIndex;
        while (outputIndex < index) {
            int alternateIndex = secondaryIndex;
            double doubleValue = nextDouble();
            secondaryIndex++;
            secondaryDArr[alternateIndex] = doubleValue;
            outputIndex = secondaryIndex;
        }
    }

    public double nextGaussian() {
        double doubleValue;
        double outputDoubleValue;
        double radius;
        if (this.gaussianCache != null) {
            double dDoubleValue = this.gaussianCache.doubleValue();
            this.gaussianCache = null;
            return dDoubleValue;
        }
        do {
            doubleValue = computeValue(-1.0d, 1.0d);
            outputDoubleValue = computeValue(-1.0d, 1.0d);
            radius = (doubleValue * doubleValue) + (outputDoubleValue * outputDoubleValue);
        } while (radius >= 1.0d);
        double dSqrt = Math.sqrt(((-2.0d) * Math.log(radius)) / radius);
        this.gaussianCache = new Double(doubleValue * dSqrt);
        return outputDoubleValue * dSqrt;
    }
}
