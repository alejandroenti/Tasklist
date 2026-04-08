package io.github.alejandroieti.tasklist;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private Stage stage;
    private Skin skin;
    private Table taskListTable;
    private TextField taskInput;
    private FitViewport viewport;

    @Override
    public void create() {
        viewport = new FitViewport(800, 500);
        stage = new Stage(viewport);
        skin = new Skin(Gdx.files.internal("skin/glassy-ui.json"));

        // Taula principal que ocupa tota la pantalla
        Table root = new Table();
        root.setFillParent(true);
        root.top().pad(20);
        stage.addActor(root);

        // Títol
        Label title = new Label("TaskList", skin, "big");
        root.add(title).colspan(2).padBottom(20);
        root.row();

        // Fila amb TextField + Botó
        taskInput = new TextField("", skin);
        taskInput.setMessageText("Escriu una nova tasca...");
        root.add(taskInput).expandX().fillX().padRight(10);

        TextButton addButton = new TextButton("Afegir", skin, "small");
        root.add(addButton).width(120).height(40);
        root.row();

        // Llista de tasques dins d'un ScrollPane
        taskListTable = new Table();
        taskListTable.top();

        ScrollPane scrollPane = new ScrollPane(taskListTable, skin);
        scrollPane.setFadeScrollBars(false);
        root.add(scrollPane).colspan(2).expand().fill().padTop(15);

        // Listener del botó per afegir tasques
        addButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                String text = taskInput.getText().trim();
                if (!text.isEmpty()) {
                    addTask(text);
                    taskInput.setText("");
                }
            }
        });

        Gdx.input.setInputProcessor(stage);
    }

    private void addTask(String text) {
        Table taskRow = new Table();

        Label taskLabel = new Label(text, skin);
        taskRow.add(taskLabel).expandX().fillX().padLeft(10);

        TextButton deleteButton = new TextButton("X", skin, "small");
        taskRow.add(deleteButton).width(40).height(30).padLeft(10);

        deleteButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                taskRow.remove();
            }
        });

        taskListTable.add(taskRow).expandX().fillX().padBottom(5);
        taskListTable.row();
    }

    @Override
    public void render() {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void dispose() {
        stage.dispose();
        skin.dispose();
    }
}
