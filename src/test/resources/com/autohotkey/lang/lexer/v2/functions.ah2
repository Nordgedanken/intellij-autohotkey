Add(x, y)
{
    return x + y
}

; same line
Greet(name := "a") { ; c
  if (x) {
    MsgBox name
  }
}
MsgBox(1)
NoBody(1)

; Whitespace variations
  Indented(x) {
  return x
}
		Tabbed(x, y)	{	return x	}	
Trailing(x)   
{   
  return x   
}   



BlankLinesBefore(x)


{
  return x
}
    
   	  
SpacedBrace(x)     	    {
}
AfterComment(x) { return x } ; trailing comment
  ; indented comment before
  Commented(x) ; between
  ; more
  {
  }   ; after
  
   Last(x)
 {
 return x
 }
   
