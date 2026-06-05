using StackApp.Contract;

namespace StackApp.Models;

public class LinkedListStack<T> : Istack<T>
{
    private LinkedList<T> _collection;



    public LinkedListStack()
    {
        _collection =new LinkedList<T>();
    }

    public LinkedListStack(IEnumerable<T> colllection) : this()
    {
        foreach(var item in colllection)
        {
            Push(item);
        }
        
    }
    public T Peek()
    {
        return _collection.First!.Value;
    }

    public T Pop()
    {
        var temp=_collection.First!.Value;
        _collection.RemoveFirst();
        return temp;
    }

    public void Push(T item)
    {
       _collection.AddFirst(item);
    }
}