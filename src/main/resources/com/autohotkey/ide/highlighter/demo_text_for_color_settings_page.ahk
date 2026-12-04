/* A block comment
*/
<DIRECTIVE>#SingleInstance</DIRECTIVE>, Force

<NORMAL_LABEL>my_label</NORMAL_LABEL>:
MsgBox Hello World ;a line comment here

<FUNCTION_DECLARATION>Add</FUNCTION_DECLARATION>(x, y) {
    return x + y
}

<HOTKEY>^+z</HOTKEY>::
Goto my_label
Return