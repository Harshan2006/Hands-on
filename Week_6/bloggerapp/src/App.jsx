import "./App.css";

import BookDetails from "./Components/BookDetails";
import BlogDetails from "./Components/BlogDetails";
import CourseDetails from "./Components/CourseDetails";

import { books, blogs, courses } from "./Components/Data";

function App() {
  const showBooks = true;
  const showBlogs = true;
  const showCourses = true;

  return (
    <div className="container">

      {showCourses && (
        <div className="column">
          <CourseDetails courses={courses} />
        </div>
      )}

      {showBooks ? (
        <div className="column">
          <BookDetails books={books} />
        </div>
      ) : null}

      {showBlogs ? (
        <div className="column">
          <BlogDetails blogs={blogs} />
        </div>
      ) : null}

    </div>
  );
}

export default App; 