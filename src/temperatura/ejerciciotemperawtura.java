package temperatura;

public class ejerciciotemperawtura {

	    private double gradosCelsius;

	    public void setGradosCelsius(double c) {
	        this.gradosCelsius = c;
	    }

	    public double getGradosCelsius() {
	        return gradosCelsius;
	    }

	    public double getGradosFarenheit() {
	        return (gradosCelsius * 9 / 5) + 32;
	    }

	    @Override
	    public String toString() {
	        return "Temperatura [Celsius=" + gradosCelsius + ", Fahrenheit=" + getGradosFarenheit() + "]";
	    }
}

