package com.example.obfuskator;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Test {
    /*asdjkbahjdbhjasbdhjabdhjashjdbhajbdhjasbdhjasbhdbashjdbyjfvatybgfkjan jlans
    sa
    as
    da
    s
    d
    as
    das
    d
    as
    d
    a
    d
    a
    s
    da

    d
    as
    d
    das
    d


     */
    private static final List<String> KEYWORDS = Arrays.asList(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch",
            "char", "class", "const", "continue", "default", "do", "double",
            "else", "enum", "extends", "final", "finally", "float", "for",
            "goto", "if", "implements", "import", "instanceof", "int",
            "interface", "long", "native", "new", "package", "private",
            "protected", "public", "return", "short", "static", "strictfp",
            "super", "switch", "synchronized", "this", "throw", "throws",
            "transient", "try", "void", "volatile", "while"
    );

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите путь к директории: ");
        String dirPath = scanner.nextLine();

        File dir = new File(dirPath);
        if (!dir.isDirectory()) {
            System.out.println("Неверный путь к директории.");
            return;
        }

        File[] javaFiles = dir.listFiles((d, name) -> name.endsWith(".java"));
        if (javaFiles == null || javaFiles.length == 0) {
            System.out.println("Файлы .java не найдены.");
            return;
        }

        for (File javaFile : javaFiles) {
            processJavaFile(javaFile);
        }

        System.out.println("Обработка завершена.");
    }

    private static void processJavaFile(File file) throws IOException {
        String content = Files.readString(file.toPath());

        // Извлечение строк
        StringPair extracted = extractStrings(content);
        String codeWithoutStrings = extracted.code;
        List<String> strings = extracted.strings;

        // Удаление комментариев
        String codeWithoutComments = removeComments(codeWithoutStrings);

        // Сжатие кода
        String compressedCode = compressCode(codeWithoutComments);

        // Поиск имени класса
        String oldClassName = findClassName(compressedCode);

        // Поиск идентификаторов
        Set<String> identifiers = findIdentifiers(compressedCode);
        identifiers.removeAll(KEYWORDS);
        identifiers.remove("true");
        identifiers.remove("false");
        identifiers.remove("null");

        // Генерация карты замены идентификаторов
        Map<String, String> identifierMap = generateIdentifierMap(identifiers);

        // Замена идентификаторов
        String newCode = replaceIdentifiers(compressedCode, identifierMap);

        // Восстановление строк
        newCode = restoreStrings(newCode, strings);

        // Определение нового имени файла
        File newFile;
        if (oldClassName != null && identifierMap.containsKey(oldClassName)) {
            String newClassName = identifierMap.get(oldClassName);
            newFile = new File(file.getParentFile(), newClassName + ".java");
        } else {
            newFile = file;
        }

        // Запись нового файла
        Files.write(newFile.toPath(), newCode.getBytes());

        // Удаление старого файла, если имя изменилось
        if (!newFile.equals(file)) {
            file.delete();
        }

        System.out.println("Обработан файл: " + file.getName() +
                (oldClassName != null ? " -> " + newFile.getName() : ""));
    }

    private static StringPair extractStrings(String code) {
        List<String> strings = new ArrayList<>();
        Pattern pattern = Pattern.compile("(\"([^\"\\\\]|\\\\.)*\")|(\"\")|('([^'\\\\]|\\\\.)*')|('')");
        Matcher matcher = pattern.matcher(code);
        StringBuffer sb = new StringBuffer();
        int index = 0;

        while (matcher.find()) {
            strings.add(matcher.group());
            matcher.appendReplacement(sb, "STRING_PLACEHOLDER_" + index++);
        }
        matcher.appendTail(sb);

        return new StringPair(sb.toString(), strings);
    }

    private static String removeComments(String code) {
        // Удаление многострочных комментариев
        code = Pattern.compile("/\\*.*?\\*/", Pattern.DOTALL).matcher(code).replaceAll("");
        // Удаление однострочных комментариев
        code = Pattern.compile("//.*", Pattern.MULTILINE).matcher(code).replaceAll("");
        return code;
    }

    private static String compressCode(String code) {
        return code.replaceAll("\\s+", " ");
    }

    private static String findClassName(String code) {
        Pattern pattern = Pattern.compile("\\bclass\\s+([a-zA-Z_$][a-zA-Z0-9_$]*)");
        Matcher matcher = pattern.matcher(code);
        return matcher.find() ? matcher.group(1) : null;
    }

    private static Set<String> findIdentifiers(String code) {
        Set<String> identifiers = new HashSet<>();
        Pattern pattern = Pattern.compile("\\b[a-zA-Z_$][a-zA-Z0-9_$]*\\b");
        Matcher matcher = pattern.matcher(code);

        while (matcher.find()) {
            identifiers.add(matcher.group());
        }
        return identifiers;
    }

    private static Map<String, String> generateIdentifierMap(Set<String> identifiers) {
        List<String> idList = new ArrayList<>(identifiers);
        idList.sort((a, b) -> b.length() - a.length());

        List<String> newNames = generateNewNames(idList.size());
        Map<String, String> map = new HashMap<>();

        for (int i = 0; i < idList.size(); i++) {
            map.put(idList.get(i), newNames.get(i));
        }
        return map;
    }

    private static List<String> generateNewNames(int count) {
        List<String> names = new ArrayList<>();

        // Генерация односимвольных имен
        for (char c = 'a'; c <= 'z'; c++) {
            if (names.size() >= count) break;
            names.add(String.valueOf(c));
        }

        // Генерация двухсимвольных имен при необходимости
        if (names.size() < count) {
            for (char c1 = 'a'; c1 <= 'z'; c1++) {
                for (char c2 = 'a'; c2 <= 'z'; c2++) {
                    if (names.size() >= count) break;
                    names.add(String.valueOf(c1) + c2);
                }
                if (names.size() >= count) break;
            }
        }

        // Генерация трехсимвольных имен при необходимости
        if (names.size() < count) {
            for (char c1 = 'a'; c1 <= 'z'; c1++) {
                for (char c2 = 'a'; c2 <= 'z'; c2++) {
                    for (char c3 = 'a'; c3 <= 'z'; c3++) {
                        if (names.size() >= count) break;
                        names.add(String.valueOf(c1) + c2 + c3);
                    }
                    if (names.size() >= count) break;
                }
                if (names.size() >= count) break;
            }
        }

        return names;
    }

    private static String replaceIdentifiers(String code, Map<String, String> identifierMap) {
        List<String> sortedIdentifiers = new ArrayList<>(identifierMap.keySet());
        sortedIdentifiers.sort((a, b) -> b.length() - a.length());

        for (String oldId : sortedIdentifiers) {
            String newId = identifierMap.get(oldId);
            code = code.replaceAll("\\b" + Pattern.quote(oldId) + "\\b", newId);
        }
        return code;
    }

    private static String restoreStrings(String code, List<String> strings) {
        for (int i = 0; i < strings.size(); i++) {
            code = code.replace("STRING_PLACEHOLDER_" + i, strings.get(i));
        }
        return code;
    }

    // Вспомогательный класс для хранения пары значений
    private static class StringPair {
        final String code;
        final List<String> strings;

        StringPair(String code, List<String> strings) {
            this.code = code;
            this.strings = strings;
        }
    }
}