### uml: class diagram
```plantuml
@startuml
package "library" #DDDDDD {
    class device {
        + device_id
        + type
        + deviceStatus

    }

    class books {
        + ISBN
        + title
        + author
        + pulisher
        + edition
        + size
        + language
        + year
        + pageNum
        + catagory
        + status
    }

    note right of students
        level field:school, college    
    end note

    class accounts {
        + ccount_id
        + name
        + email
        + age
        + gender
        + phoneNumber
        + password
        + books checkouts
        + num_books_checkedOut
    }
    class students{
        + level
        + institution
    }
    class faculty{
        + salary
        + shift
        + position
    }
    class visitors{
    }

    accounts *-- device
    accounts *--{ faculty
    accounts *--{ visitors
    accounts *--{ students

@enduml