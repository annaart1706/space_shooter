package ru.samsung.gamestudio.objects;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import ru.samsung.gamestudio.GameResources;
import ru.samsung.gamestudio.GameSettings;

public class ExplosionObject extends GameObject {


    private Animation<TextureRegion>  walkAnimation;

    private float stateTime; // Хранит общее время анимации

    public ExplosionObject(int x, int y, World world){
        super(GameResources.EXPLOSION_IMG_PATH, x, y, GameSettings.EXPLOSION_SIZE, GameSettings.EXPLOSION_SIZE, (short)0, world);

        int cols = 8, rows=6;
        int frameWidth = texture.getWidth() / cols;
        int frameHeight = texture.getHeight() / rows;
        TextureRegion[][] cells = TextureRegion.split(texture, frameWidth, frameHeight);

        // Создаем ОДНОМЕРНЫЙ массив
        TextureRegion[] animationFrames = new TextureRegion[cols * rows];
        int index = 0;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                animationFrames[index] = cells[row][col];
                index++;
            }
        }


        // Создаем анимацию. 0.05f — это скорость (кадр меняется каждые 0.05 секунды)
         walkAnimation = new Animation<TextureRegion>(0.05f, animationFrames);

        // Сбрасываем таймер в 0
        stateTime = 0f;

    }

    @Override
    public void draw(SpriteBatch batch){
        // 1. Прибавляем прошедшее время к нашему таймеру
        stateTime += Gdx.graphics.getDeltaTime();

        // 2. Получаем нужный кадр, соответствующий текущему времени
        TextureRegion currentFrame = walkAnimation.getKeyFrame(stateTime);

        // 3. Отрисовываем этот кадр на экране
        batch.draw(currentFrame, getX(), getY());
    }
}
