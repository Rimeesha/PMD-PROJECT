import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PostDao {

    @Insert
    suspend fun insertPost(post: PostEntity)

    @Query("SELECT * FROM posts ORDER BY createdTime DESC")
    suspend fun getAllPosts(): List<PostEntity>

    @Query("SELECT * FROM posts WHERE postId = :id")
    suspend fun getPostById(id: Int): PostEntity
}
