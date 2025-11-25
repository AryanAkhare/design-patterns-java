// Strategy Interface – defines sorting behavior
interface SortStrategy {
    void sort(int[] numbers);
}

// ConcreteStrategy – Insertion Sort
class InsertionSort implements SortStrategy {
    @Override
    public void sort(int[] numbers) {
        System.out.println("Sorting array using Insertion Sort strategy");
    }
}

// ConcreteStrategy – Bubble Sort
class BubbleSort implements SortStrategy {
    @Override
    public void sort(int[] numbers) {
        System.out.println("Sorting array using Bubble Sort strategy");
    }
}

// ConcreteStrategy – Quick Sort
class QuickSort implements SortStrategy {
    @Override
    public void sort(int[] numbers) {
        System.out.println("Sorting array using Quick Sort strategy");
    }
}

// Context – maintains reference to a SortStrategy
class Context {
    private SortStrategy strategy;

    public Context(SortStrategy strategy) {
        this.strategy = strategy;
    }

    // Execute the strategy
    public void arrange(int[] input) {
        strategy.sort(input);
    }

    // Change strategy dynamically
    public SortStrategy setStrategy(SortStrategy strategy) {
        return strategy;
    }
}

// Client – selects strategies and runs them
public class StrategyExample {
    public static void main(String[] args) {
        int[] array = {5, 3, 1, 4, 2};

        // Initial strategy: Bubble Sort
        Context context = new Context(new BubbleSort());
        context.arrange(array);

        // Change strategy at runtime: Quick Sort
        context.setStrategy(new QuickSort());
        context.arrange(array);

        // Change strategy again: Insertion Sort
        context.setStrategy(new InsertionSort());
        context.arrange(array);
    }
}
// SortStrategy → Strategy interface.

// BubbleSort, QuickSort, InsertionSort → ConcreteStrategy classes.

// Context → uses a strategy object; can swap strategies at runtime.

// StrategyDemo → client decides which algorithm to use.