import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey(autoGenerate = true)
    val postId: Int = 0,
    val title: String,
    val content: String,
    val category: String,
    val createdTime: Long
)
