package org.example;

import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.objects.*;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

import java.util.ArrayList;

public class TelegramBachataTerms extends MultiSessionTelegramBot {
    public static final String TELEGRAM_BOT_NAME = "BachataTermsBot"; //TODO: добавь имя бота в кавычках
    public static final String TELEGRAM_BOT_TOKEN = "8259713221:AAFDeW5rBLhFXZXD0MNIc52Eu-XEm06CmKA"; //TODO: добавь токен бота в кавычках

    private String dialogMode = "empty";

    public TelegramBachataTerms() { super(TELEGRAM_BOT_NAME, TELEGRAM_BOT_TOKEN); }

    @Override
    public void onUpdateEventReceived(Update updateEvent) throws Exception {
        String message = getMessageText();
        String query = getCallbackQueryButtonKey();

        if (message.equals("/start") || query.equals("start")) {
            dialogMode = query;
            sendTextButtonsMessage("Привет) Помогу вспомнить материал занятий по бачате!!!" +
                    "\nТебе доступны следующие команды:",
                    "Главное меню бота", "start",
                    "Просмотр базовых фигур", "basicSteps",
                    "Просмотр связок", "partnerWork",
                    "Просмотр футворков", "footWorks");

            showMainMenu("Главное меню бота", "/start",
                    "Просмотр базовых фигур", "/basicSteps",
                    "Просмотр связок", "/choreography",
                    "Просмотр футворков", "/footworks");
            return;
        }

        if (message.equals("/basicSteps") || query.equals("basicSteps")) {
            dialogMode = query;
            sendTextButtonsMessage("Какой раздел фигур тебе хочется повторить?",
                    "Базовые шаги", "basic_steps",
                    "Кросс шаги", "cross_steps",
                    "Повороты", "turns",
                    "Волны", "body_roll",
                    "Пластика круговая", "roll");
            return;
        }

        if (dialogMode.equals("basicSteps")  && !isMessageCommand()) {
            switch (query) {
                case "basic_steps":
                    sendTextButtonsMessage("Какую фигуру тебе хочется повторить?",
                            "Базовый шаг", "basic_step",
                            "Доминиканский базовый шаг", "dominican_basic",
                            "Сенсуаль базовый шаг", "sensual_basic",
                            "Приставной шаг", "step_tap",
                            "Сайд степ", "side_step",
                            "Квадрат", "bachata_box",
                            "Зиг-заг", "zig_zag",
                            "Ромпе", "rompeAdelante",
                            "Компано", "compano",
                            "Точка-слайд", "openBreak");
                    return;
                case "cross_steps":
                    sendTextButtonsMessage("Какую фигуру тебе хочется повторить?",
                            "Кросс шаг на 1", "cross_step_on_1",
                            "Кросс шаг на 2", "cross_step_on_2",
                            "Кросс шаг на 3", "cross_step_on_3",
                            "Мадридский шаг", "diagonal_step",
                            "Крис Крос", "cris_cros");
                    return;
                case "turns":
                    sendTextButtonsMessage("Какую фигуру тебе хочется повторить?",
                            "Поворот", "turn",
                            "Обратный поворот", "reverse_turn",
                            "Поворот на 2", "prep-turn",
                            "Поворот на 3", "turn_on_3",
                            "Спин поворот", "spin",
                            "Хук поворот", "hook",
                            "Доминиканский поворот", "dominican_turn");
                    return;
                case "body_roll":
                    sendTextButtonsMessage("Какую фигуру тебе хочется повторить?",
                            "Волна вперед", "basic_body_roll",
                            "Волна в сторону", "side_body_roll",
                            "Обратная волна в сторону", "reverse_side_body_roll",
                            "Обратная волна вперед", "reverse_basic_body_roll",
                            "Ротации", "rotation",
                            "Изоляция", "isolation",
                            "Камбре", "cambre");
                    return;
                case "roll":
                    sendTextButtonsMessage("Какую фигуру тебе хочется повторить?",
                            "Хедрол", "head_roll",
                            "Пинца", "pinca",
                            "Кулито", "culito",
                            "Циркула", "circula",
                            "Пикчу", "pikchu",
                            "Восьмерка головой", "vertolet");
                    return;
            }
            return;
        }

        if (message.equals("/partnerWork") || query.equals("partnerWork")) {
            dialogMode = query;
            sendTextButtonsMessage("Предлагаю тебе узнать/вспомнить данную хореографию:",
                    "Варианты хедрола", "variation_head_roll",
                    "Варианты пинцы", "variation_pinca",
                    "Варианты кулито", "variation_culito",
                    "Варианты волн", "variation_body_roll");
            return;
        }

        if (dialogMode.equals("partnerWork")  && !isMessageCommand()) {
            sendTextMessage("Тут будут варианты парной работы)))");
            return;
        }

        if (message.equals("/footWorks") || query.equals("footWorks")) {
            dialogMode = query;
            sendTextButtonsMessage("Какой футворк тебе хочется повторить?",
                    "Точки между счетами", "tap_on_1_2_3_4",
                    "Трипл степ", "tripl_step",
                    "Чу-чу", "chu-chu",
                    "Пико_пико", "piko-piko",
                    "Падабуре", "padebure",
                    "Мамбо", "mambo",
                    "Сакаито", "sakaito",
                    "Сантьего", "santyago",
                    "Эскалера", "ascalera",
                    "Триангула степ", "triangula_step",
                    "Бас шаг", "bass_step",
                    "Ча-ча", "cha-cha");
            return;
        }

        if (dialogMode.equals("footWorks") && !isMessageCommand()) {
            sendTextMessage("Тут будут футворки)))");
            return;
        }
    }

    public static void main(String[] args) throws TelegramApiException {
        TelegramBotsApi telegramBotsApi = new TelegramBotsApi(DefaultBotSession.class);
        telegramBotsApi.registerBot(new TelegramBachataTerms());
    }
}