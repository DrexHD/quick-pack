plugins {
	`multiloader-loader`
	`neoforge-mutex`
	id("net.neoforged.moddev") version "2.0.149"
}

neoForge {
	version = versionedProp("neoforge")

	runs {
		register("client") {
			client()
			ideName = "NeoForge Client (${project.path})"
			gameDirectory = project.file("run")
		}
		register("server") {
			server()
			ideName = "NeoForge Server (${project.path})"
			gameDirectory = project.file("run")
		}
	}

	mods {
		register("quick_pack") {
			sourceSet(sourceSets.main.get())
		}
	}
}

publishMods {
	file.set(tasks.jar.get().archiveFile)
}
