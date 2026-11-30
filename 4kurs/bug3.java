public boolean isValidHumidity(double humidity) {
    return Double.isFinite(humidity)
            && humidity >= 0
            && humidity <= 100;
}