// CHS CS 0401
// MySBuilder class.  You must implement this class for Assignment 4.  A shell of
// the class is already provided -- you must fill in the method bodies.

// Note 1: All code for these methods must be your own!  Do not copy these methods
// from code on the internet.  If you do so it will be a violation of the student
// academic integrity code!

// Note 2: You may NOT use StringBuilder or StringBuffer or any similar class in
// any of these methods!  You also may not use String for anything other than the
// argument and return object types (when needed) - i.e. you may not create String 
// objects in order to use String methods to perform any of the methods here.

// Note 3: Some of the methods have additional requirements / restrictions.  Read
// the comments for each method carefully before implementing it.

import java.util.ArrayList;

public class MySBuilder extends SimpleSBuilder
{
	// Data is inherited
	// See SimpleSBuilder for inherited methods
	
	// Redefining inherited constructors to get correct type
	public MySBuilder(int capacity)
	{
		super(capacity);
	}
	
	public MySBuilder(String str)
	{
		super(str);
	}
	
	public MySBuilder(char [] str)
	{
		// Build a new MySBuilder from an array of char
		// Array length should be twice the length of str
      super(str.length * 2);
      for (int x = 0; x < str.length; x++)
      {
         data[len] = str[x];
         len++;
      }
	}
	
	public MySBuilder(MySBuilder old)
	{
		// Copy constructor
		// Array length should be twice the logical size of old
      super(old.length() * 2);
      for (int x = 0; x < old.length(); x++)
      {
         data[len] = old.charAt(x);
         len++;
      }
	}
	
	// For all append methods, if the additional characters will
	// fit in the array, just add them.  If they will not fit, resize
	// the array to twice the logical size of the resulting SBuilder
	// (so it is exactly 1/2 full following the operation)
	
	public MySBuilder append(String str)
	{
		// Append str to end of this MySBuilder
		// return this
      if ((len + str.length()) >= data.length)
      {
         // Resize array if needed
         resize((len + str.length()) * 2);
      }
      for (int x = 0; x < str.length(); x++)
      {
         char c = str.charAt(x);
         data[len] = c;
         len += 1;
      }
      // Create the MySBuilder Object to return
      return this;
	}
	
	public MySBuilder append(MySBuilder S)
	{
		// Append S to end of this MySBuilder
		// return this
      if ((len + S.data.length) >= data.length)
      {
         // Resize array if needed
         resize((len + S.len) * 2);
      }
      for (int x = 0; x < S.len; x++)
      {
         char c = S.data[x];
         data[len] = c;
         len += 1;
      }
      // Create the MySBuilder Object to return
      return this;

	}
	
	public MySBuilder append(char [] str)
	{
		// append str to end of this MySBuilder
		// return this
      if ((len + str.length) >= data.length)
      {
         // Resize array if needed
         resize((len + str.length) * 2);
      }
      for (int x = 0; x < str.length; x++)
      {
         char c = str[x];
         data[len] = c;
         len += 1;
      }
      // Create the MySBuilder Object to return
      return this;
	}
	
	public MySBuilder append(char c)
	{
		// append c to end of this MySBuilder
		// return this
      data[len] = c;
      len += 1;
      if (len == data.length)
      {
         // Resize array if needed
         resize(len * 2);
      }
      // Create the MySBuilder Object to return
      return this;
	}
	
	public MySBuilder delete(int start, int end)
	{
		// delete characters from start (inclusive) to end (exclusive)
		// from this MySBuilder, shifting to fill in the gap.  If range
		// is invalid do nothing.
		// return this
      if (start < len && start >= 0)
      {
         char[] temp = new char[len];
         int difference;
         if (end < len)
         {
            // If removed end is within existing array
            difference = end - start;
            len -= difference;
         }
         else
         {
            // If removed end is past the end of existing array
            difference = len - start;
            len -= difference;
         }
         for (int x = 0; x < start; x++)
         {
            // Set first part of redone array as the same
            temp[x] = data[x];
         }
         for (int x = start; x < len; x++)
         {
            // Set part of array after the removed index all moved to shift the gap
            temp[x] = data[x + difference];
         }
         data = temp;
      }
      return this;
	}
	
	public MySBuilder deleteCharAt(int index)
	{
		// delete char at index from this MySBuilder, shifting to fill in the 
		// gap.  If index is invalid do nothing
		// return this
      if (index < len && index >= 0)
      {
         char[] temp = new char[len];
         len -= 1;
         for (int x = 0; x < index; x++)
         {
            // Set first part of redone array as the same
            temp[x] = data[x];
         }
         for (int x = index; x < len; x++)
         {
            // Set part of array after the removed index all moved to shift the gap
            temp[x] = data[x + 1];
         }
         data = temp;
      }
      return this;
	}
	
	public int indexOf(String str)
	{
		// return the beginning index where str matches a substring within
		// this MySBuidler.  If there is no match return -1.
      for (int x = 0; x <= len - str.length(); x++)
      {
         boolean match = true;
         for (int i = 0; i < str.length(); i++)
         {
            if (data[x + i] != str.charAt(i))
            {
               match = false;
               break;
            }
         }
         if (match)
         {
            // If there is a match reutrn where
            return x;
         }
      }
      // if no match return -1
      return -1;
	}

	public int indexOf(String str, int fromIndex)
	{
		// return the beginning index where str matches a substring within
		// this MySBuilder, starting the search at location fromIndex.
		// If there is no match return -1.
      if (fromIndex < 0||fromIndex > len)
      {
         return -1;
      }
      for (int x = fromIndex; x <= len - str.length(); x++)
      {
         boolean match = true;
         for (int i = 0; i < str.length(); i++)
         {
            if (data[x + i] != str.charAt(i))
            {
               match = false;
               break;
            }
         }
         if (match)
         {
            // If there is a match reutrn where
            return x;
         }
      }
      // if no match return -1
      return -1;
	}

	public MySBuilder insert(int offset, String str)
	{
		// insert str into this MySBuilder, beginning at index offset.  Shift
		// any existing characters to the right to make space.  If offset < 0
		// or offset > len do nothing.  If the array must be resized, it should
		// be twice the size of the resulting string.
		// return this
      if (offset <= len && offset >= 0)
      {
         if (len + str.length() >= data.length)
         {
            // Resize array if needed
            resize((len + str.length()) * 2);
         }
         char[] temp = new char[data.length];
         for (int x = 0; x < offset; x++)
         {
            // Set first part of redone array as the same
            temp[x] = data[x];
         }
         for (int x = 0; x < str.length(); x++)
         {
            char c = str.charAt(x);
            temp[offset] = c;
            len += 1;
            offset += 1;
         }
         for (int x = offset; x < len; x++)
         {
            // Set part of array after the added index all shifted
            temp[x] = data[x - str.length()];
         }
         data = temp;
      }
      return this;
	}

	public MySBuilder insert(int offset, char [] str)
	{
		// Same as above but with array of char argument
      if (offset <= len && offset >= 0)
      {
         if ((len + str.length) >= data.length)
         {
            // Resize array if needed
            resize((len + str.length) * 2);
         }
         char[] temp = new char[len + str.length];
         for (int x = 0; x < offset; x++)
         {
            // Set first part of redone array as the same
            temp[x] = data[x];
         }
         for (int x = 0; x < str.length; x++)
         {
            char c = str[x];
            temp[offset] = c;
            len += 1;
            offset += 1;
         }
         for (int x = offset; x < len; x++)
         {
            // Set part of array after the added index all shifted
            temp[x] = data[x - str.length];
         }
         data = temp;
      }
      return this;
	}
	
	public MySBuilder insert(int offset, char c)
	{
		// Same as above but with char argument
      if (offset <= len && offset >= 0)
      {
         char[] temp = new char[len + 1];
         for (int x = 0; x < offset; x++)
         {
            // Set first part of redone array as the same
            temp[x] = data[x];
         }
         temp[offset] = c;
         len += 1;
         if (len == data.length)
         {
            // Resize array if needed
            resize(len * 2);
         }
         for (int x = offset + 1; x < len; x++)
         {
            // Set part of array after the added index all shifted
            temp[x] = data[x - 1];
         }
         data = temp;
      }
      return this;
	}
	
	public MySBuilder insert(int offset, MySBuilder S)
	{
		// Same as above but with MySBuilder argument
      if ((len + S.data.length) >= data.length)
      {
         // Resize array if needed
         resize((len + S.len) * 2);
      }
      if (offset <= len && offset >= 0)
      {
         char[] temp = new char[len + S.data.length];
         for (int x = 0; x < offset; x++)
         {
            // Set first part of redone array as the same
            temp[x] = data[x];
         }
         for (int x = 0; x < S.data.length; x++)
         {
            char c = S.data[x];
            temp[offset] = c;
            len += 1;
            offset += 1;
         }
         for (int x = offset; x < len; x++)
         {
            // Set part of array after the added index all shifted
            temp[x] = data[x - S.data.length];
         }
         data = temp;
      }
      return this;
	}

	public MySBuilder replace(int start, int end, String str)
	{
		// Remove the characters from start (inclusive) to end (exclusive)
		// and insert str starting at start.  Do not call delete followed
		// by insert, since this will require shifting twice within the 
		// array and is very inefficient.  You should shift only one time
		// (the direction depends on the relative lengths of the substring
		// removed vs the string inserted).  Note that if the lengths of
		// the removed and inserted strings are the same, you should not
		// shift at all.
		// return this
      if (start <= len && start >= 0)
      {
         int newLen = len - (end - start) + str.length();
         if (newLen > data.length)
         {
            resize(2 * newLen);
         }
         if (str.length() != (end-start))
         {
            int shift = str.length() - (end - start);
            if (shift > 0)
            {
               for (int x = len - 1;x >= end; x--)
               {
                  data[x + shift] = data[x];
               }
            }
            else
            {
               for (int x = end; x < len; x++)
               {
                  data[x + shift] = data[x];
               }
            }
         }
         
         len = newLen;
      }
      for (int x = 0; x < str.length(); x++)
      {
         data[start + x] = str.charAt(x);
      }
      return this;
	}
	
	public String substring(int start, int end)
	{
		// return a new String which is the substring of this MySBuilder
		// from start (inclusive) to end (exclusive).  If the range is 
		// invalid return null
      if (start <= len && start >= 0)
      {
         char[] str = new char[end - start];
         for (int x = start; x < end; x++)
         {
            str[x - start] = data[x];
         }
         return new String(str);
      }
      else
      {
         return null;
      }
	}
	
	public String [] split(char delim)
	{
		// Simplified split method returns array of String which the delim
		// character will divide the MySBuilder into.  Be careful of special
		// cases where delim occurs in consecutive locations or at the front
		// or end of the MySBuilder.  In these cases the extra delim characters
		// should be ignored.  See examples in SBuilderTest.java.  You MAY NOT
		// use any predefined split() method or variant thereof to do this method.
		// It must be done from scratch on the underlying array of characters.
		// You may use an ArrayList<String> to store your temporary results, and
		// the ArrayList method toArray(T [] a) method to return them.  See the
		// ArrayList API for details.
      ArrayList<String> result = new ArrayList<>();
      int start = 0;
      for (int x = 0; x < len; x++)
      {
         if (data[x] == delim)
         {
            if (x > start)
            {
               result.add(new String(data, start, x - start));
            }
            start = x + 1;
         }
      }
      
      if (start < len)
      {
         result.add(new String(data, start, len - start));
      }
      return result.toArray(new String[0]);
	}
}