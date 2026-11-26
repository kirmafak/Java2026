import java.util.ArrayList;
import java.util.Collections;

public class ArrayListColor {
    public static void main(String[] args) {
        //1 
        ArrayList<String> colors = new ArrayList<String>();
        colors.add("Червоний");
        colors.add("Зелений");
        colors.add("Синiй");
        colors.add("Жовтий");
        colors.add("Бiлий");
        System.out.println("1. Початковий список: " + colors);

        // 2
        System.out.println("\n2. Iтерацiя по елементах:");
        for (String color : colors) {
            System.out.println("\t" + color);
        }

        // 3
        colors.add(0, "Оранжевий");
        System.out.println("\n3. Пiсля вставки на першу позицiю: " + colors);

        // 4
        int index = 2;
        System.out.println("\n4. Елемент з iндексом " + index + ": " + colors.get(index));

        // 5
        colors.set(1, "Пурпурний");
        System.out.println("\n5. Пiсля оновлення елемента з iндексом 1: " + colors);

        // 6
        colors.remove(2);
        System.out.println("\n6. Пiсля видалення третього елемента: " + colors);

        // 7 
        String target = "Жовтий";
        if (colors.contains(target)) {
            System.out.println("\n7. Елемент \"" + target + "\" знайдено, iндекс: "
                    + colors.indexOf(target));
        } else {
            System.out.println("\n7. Елемент \"" + target + "\" не знайдено");
        }

        // 8
        Collections.sort(colors);
        System.out.println("\n8. Вiдсортований список: " + colors);

        // 9
        ArrayList<String> copy = (ArrayList<String>)colors.clone();   
        System.out.println("\n9. Копiя списку: " + copy);

        // 10
        Collections.reverse(colors);
        System.out.println("\n10. Список пiсля reverse(): " + colors);

        // 11
        System.out.println("\n11. colors.equals(copy): " + colors.equals(copy));
        Collections.reverse(colors); 
        System.out.println("\tПiсля повторного reverse(), colors.equals(copy): " + colors.equals(copy));

        // 12
        copy.clear();
        System.out.println("\n12. Список copy пiсля clear(): " + copy);

        // 13
        System.out.println("\n13. copy.isEmpty(): " + copy.isEmpty());
        System.out.println("\tcolors.isEmpty(): " + colors.isEmpty());

        // 14
        colors.ensureCapacity(50);
        System.out.println("\n14. Мiсткiсть збiльшено до щонайменше 50 елементiв; "
                + "поточний розмiр: " + colors.size());

        // 15
        colors.trimToSize();
        System.out.println("\n15. Мiсткiсть обрiзано до поточного розмiру: " + colors.size());
    }
}
