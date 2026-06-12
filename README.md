## 🗄️ `user_table` — Room Database Entity

```kotlin
@Entity(tableName = "user_table")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "first_name") val name: String,
    val age: Int,
    val Price: Int,
    val bio: String
)
```

### 📋 Table Structure

| Column | Field | Type | Notes |
|--------|-------|------|-------|
| `id` | `id` | `INT` | 🔑 Primary Key, auto-generated |
| `first_name` | `name` | `TEXT` | Mapped via `@ColumnInfo` |
| `age` | `age` | `INT` | — |
| `Price` | `Price` | `INT` | — |
| `bio` | `bio` | `TEXT` | — |

### 🧪 Sample Data

| id | first_name | age | Price | bio |
|----|------------|-----|-------|-----|
| 1 | Rahim | 24 | 1200 | Android developer from Dhaka |
| 2 | Karim | 31 | 850 | Loves cricket and coding at night |
| 3 | Nadia | 27 | 2500 | UI/UX designer, Chittagong based |
| 4 | Farhan | 19 | 400 | Student, learning Jetpack Compose |

### 💡 Insert Example

```kotlin
val user = User(
    name = "Rahim",
    age = 24,
    Price = 1200,
    bio = "Android developer from Dhaka"
)
userDao.insert(user)
```
