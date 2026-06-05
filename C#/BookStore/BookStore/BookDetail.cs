using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;

namespace BookStore
{
    public class BookDetail
    {
        public int BookDetailId { get; set; }


        public int BookId { get; set; }

         
        public string ISBN { get; set; }


        public string Publisher { get; set; }

        public Book Book { get; set; }


        public ICollection<BookAuthor> BookAuthors { get; set; }
      
    }
}