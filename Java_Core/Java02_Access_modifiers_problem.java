package Java_Core;

public class Java02_Access_modifiers_problem {
    public static class Cylinder{
        private float radius;
        private float height;

        public float getRadius() {
            return radius;
        }

        public void setRadius(float radius) {
            this.radius = radius;
        }

        public float getHeight() {
            return height;
        }

        public void setHeight(float height) {
            this.height = height;
        }
        public float volume_of_cylinder(float a, float b){
            this.height=a;
            this.radius=b;
            return (float) (Math.PI*(b*b)*a);
        }
        public float surface_area(float a, float b){
            this.height=a;
            this.radius=b;
            return (float) ((2*Math.PI*b*a)+(2*Math.PI*(b*b)));
        }
    }
    public static void main(String[]args){
        Cylinder cyl= new Cylinder();
        cyl.setHeight(12f);
        cyl.setRadius(9f);
        System.out.println(cyl.getHeight());
        System.out.println(cyl.getRadius());

        System.out.println(cyl.volume_of_cylinder(cyl.height, cyl.radius));
        System.out.println(cyl.surface_area(cyl.height, cyl.radius));
    }
}
