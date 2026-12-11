package info.gianlucacosta.chronos.ide

import info.gianlucacosta.helios.fx.app.{AppBase, AppInfo, AppMain, SplashStage}
import javafx.stage.Stage
import info.gianlucacosta.omnieditor.OmniEditor

object App extends AppMain[App](classOf[App])

class App extends AppBase(AppInfo) {
  override def startup(appInfo: AppInfo, splashStage: SplashStage, primaryStage: Stage): Unit = {
    splashStage.statusText = "Creating OmniEditor..."
    val omniEditor = new OmniEditor(new IdeStrategy)

    splashStage.statusText = "Starting OmniEditor..."
    omniEditor.start(primaryStage)
  }
}