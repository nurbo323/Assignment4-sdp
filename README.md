Objective:
The goal of this assignment was to implement the Bridge pattern to separate the character types (e.g., Warrior, Mage) from their combat styles (e.g., Sword Fighting, Magic Casting). This design pattern allows for flexibility, enabling you to modify the combat style without changing the character class, and vice versa.

Implementation Overview:
In this project, I designed a system with the following structure:

Abstraction (Character): The Character class is abstract and defines the basic behavior for all characters. It contains a reference to a CombatStyle, which is the implementer in the pattern.

Implementer (CombatStyle): The CombatStyle interface defines the general method fight(), which is implemented by different concrete classes representing combat styles.

Concrete Implementers (e.g., SwordFighting, MagicCasting): These classes provide specific implementations of the fight() method. For example, the SwordFighting class prints "Fighting with a sword!", while MagicCasting prints "Casting magic spells!".

Refined Abstractions (e.g., Warrior, Mage): These classes represent specific characters. They extend the Character class and implement the performCombat() method, which delegates the combat action to the CombatStyle.

Key Concepts and Benefits:

Separation of Concerns: The Bridge pattern allows the character's type (e.g., Warrior, Mage) to be defined separately from their combat style (e.g., Sword Fighting, Magic Casting). This makes it easy to add new characters or combat styles without affecting existing code.

Extensibility: By using this pattern, I can add new combat styles or character types without needing to modify the existing classes, which follows the open/closed principle.

Flexibility: The Bridge pattern allows the combination of different characters with various combat styles at runtime, making the system highly flexible.

Conclusion:
The Bridge pattern was successfully applied to create a game character and combat system where the character types and combat styles are decoupled. This architecture ensures that the system is easy to extend and modify, supporting future enhancements like new characters or combat styles without the need for significant changes to existing code.
