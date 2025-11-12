public class CacheTest {
    public static void main(String[] args) {
        System.out.println("=== Тест с строками ===");
        Cache<String> cache = new Cache<>(3);
        
        cache.add("яблоко");
        cache.add("банан");
        cache.add("вишня");
        System.out.println("После 3 добавлений: " + cache.getFirst() + " - " + cache.getLast());
        
        cache.add("дата");
        System.out.println("После 4 добавлений: " + cache.getFirst() + " - " + cache.getLast());
        
        System.out.println("Есть 'банан'? " + cache.exists("банан"));
        System.out.println("Элемент 1: " + cache.getItemByIndex(1));
        
        cache.remove("банан");
        System.out.println("После удаления 'банан': " + cache.exists("банан"));
        
        System.out.println("\n=== Тест с числами ===");
        Cache<Integer> numberCache = new Cache<>(2);
        
        numberCache.add(10);
        numberCache.add(20);
        numberCache.add(30);
        
        System.out.println("Первый: " + numberCache.getFirst());
        System.out.println("Последний: " + numberCache.getLast());
    }
}