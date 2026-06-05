namespace StackApp.Contract;

public interface Istack<T>
{
    void Push(T item);
    T Pop();
    T Peek();
}