import com.android.build.api.dsl.LibraryExtension
import com.masterjayr.convention.ExtensionType
import com.masterjayr.convention.addUiLayerDependencies
import com.masterjayr.convention.configureAndroidCompose
import com.masterjayr.convention.configureBuildTypes
import com.masterjayr.convention.configureKotlinAndroid
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.kotlin

class AndroidFeatureUiComposeConventionPlugin: Plugin<Project> {
    override fun apply(target: Project) {
        target.run {
            pluginManager.run {
                apply("runique.android.library.compose")
            }

            dependencies {
                addUiLayerDependencies(target)
            }

        }


    }
}