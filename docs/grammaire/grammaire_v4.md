```
<expr>              ::= <or_expr>

<or_expr>           ::= <and_expr> <or_expr'>
<or_expr'>          ::= "or" <and_expr> <or_expr'>
                        | ε

<and_expr>          ::= <not_expr> <and_expr'>
<and_expr'>         ::= "and" <not_expr> <and_expr'>
                        | ε

<not_expr>          ::= "not" <not_expr>
                        | <comparison_expr>

<comparison_expr>   ::= <add_expr> <comparison_expr'>
<comparison_expr'>  ::= ( "==" | "!=" | "<" | ">" | "<=" | ">=" )
                        <add_expr> <comparison_expr'>
                        | ε

<add_expr>          ::= <mul_expr> <add_expr'>
<add_expr'>         ::= ( "+" | "-" ) <mul_expr> <add_expr'>
                        | ε

<mul_expr>          ::= <unary_expr> <mul_expr'>
<mul_expr'>         ::= ( "*" | "//" | "%" ) <unary_expr> <mul_expr'>
                        | ε

<unary_expr>        ::= ( "+" | "-" ) <unary_expr>
                        | "not" <unary_expr>
                        | <primary>

<primary>           ::= <ident>
                         | <const>
                         | "(" <expr> ")"
                         | "[" <expr_list> "]"

<expr_list>         ::= <expr> ( "," <expr> )*
                         | ε
```