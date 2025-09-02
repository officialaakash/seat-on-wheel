package com.seatOnWheels.seat_on_wheels.util;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;
import org.springframework.beans.BeanUtils;

public class BeanCopyUtils {

    /**
     * Copies non-null and non-blank properties from source to target.
     */
    public static <S, T> void copyNonNullAndNonBlankProperties(S source, T target) {
        BeanUtils.copyProperties(source, target, getNullOrBlankPropertyNames(source));
    }

    /**
     * Finds property names that are null or blank in the source.
     */
    private static String[] getNullOrBlankPropertyNames(Object source) {
        final Set<String> emptyNames = new HashSet<>();
        for (Field field : source.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                Object value = field.get(source);
                if (value == null) {
                    emptyNames.add(field.getName());
                } else if (value instanceof String && ((String) value).isBlank()) {
                    emptyNames.add(field.getName());
                }
            } catch (IllegalAccessException ignored) {}
        }
        return emptyNames.toArray(new String[0]);
    }
}
