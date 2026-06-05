using StackApp.Contract;

namespace StackApp.Models;

public class Stack<T> : Istack<T>
{
    private Istack<T> _stack;
    public Stack()
    {
         _stack = new LinkedListStack<T>();
    }

    public Stack(IEnumerable<T> collection)
    {
        _stack = new LinkedListStack<T>();
        foreach(var item in collection)
        {
            _stack!.Push(item);
        }
    }
    public T Peek()
    {
        return _stack.Peek();
    }

    public T Pop()
    {
        return _stack.Pop();
    }

    public void Push(T item)
    {
        _stack.Push(item);
    }
}