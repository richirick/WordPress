WordPress Client App (Educational Project) 📱🗞️
An educational mobile application for browsing blogs and posts on the WordPress platform. The project demonstrates skills in building a modern UI, working with lists, and ensuring a stable mobile client experience.

✨ Key Features

	Responsiveness: Full tablet support and landscape orientation using NestedScrollView and flexible layouts.

	Thoughtful UI/UX:

	Multi-touch protection (prevents simultaneous taps on multiple elements)

	Use of modern Material Design components (Cards, FloatingActionButton)

	Custom image styling (rounded corners via ShapeAppearance)

	Navigation Drawer: A convenient side menu for navigating between app sections (My Blogs, Profile, Categories).

	Dynamic Headers: The Toolbar automatically adapts to context (blog name or post title).

🛠 Tech Stack

	Language: Kotlin

	UI: ConstraintLayout (complex layouts), RecyclerView (optimized lists)

	Architecture:
	Use of a base Activity (BaseNavigationActivity) to avoid navigation code duplication.

Libraries:

	Material Components — UI styling

🏗 Project Structure

	BlogsActivity — screen with the user’s list of available blogs

	BlogPostsActivity — feed of posts from the selected blog

	PostDetailActivity — article reading screen with “Share” and “Bookmarks” features

	ProfileActivity — profile settings screen with full scroll support in any orientation

🚀 How to Run

	Clone the repository:
	git clone https://github.com/your_username/wordpress-app.git

	Open the project in Android Studio.

	Wait for Gradle sync to complete.

	Run on an emulator or a real device (Android 7.0+).
