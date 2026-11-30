public class bug1 {

    public String analyzeHumidity(double humidity) {

        if (humidity < 30) {
            return "Требуется полив (Критический уровень)";

        } else if (humidity <= 75) {
            return "Нормальные условия";

        } else {
            return "Избыточная влажность";
        }
    }
}