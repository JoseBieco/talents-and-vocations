package com.josebieco.talentsvocations.effect;
import com.josebieco.talentsvocations.event.TickEvent;
import com.josebieco.talentsvocations.event.ServerStoppedEvent;

import com.josebieco.talentsvocations.TalentsVocations;

import java.util.ArrayList;
import java.util.List;

/** Fila de ações para o próximo tick do servidor (replantio, espera de reprodução, etc.). */
public final class NextTick {

    static final List<Runnable> TASKS = new ArrayList<>();

    private NextTick() {}

    /** Executa a tarefa no fim do próximo tick do servidor; tarefas agendadas durante a execução rodam no tick seguinte. */
    public static void schedule(Runnable task) {
        TASKS.add(task);
    }

    public static void onServerTick(TickEvent.ServerTickEvent.Post event) {
        if (TASKS.isEmpty()) return;
        List<Runnable> tasks = new ArrayList<>(TASKS);
        TASKS.clear();
        for (Runnable task : tasks) {
            try {
                task.run();
            } catch (RuntimeException e) {
                TalentsVocations.LOGGER.error("Falha numa tarefa agendada para o próximo tick", e);
            }
        }
    }

    /** Descarta tarefas pendentes: elas guardam o mundo antigo e não podem rodar no próximo mundo aberto na mesma JVM. */
    public static void onServerStopped(ServerStoppedEvent event) {
        TASKS.clear();
    }
}
