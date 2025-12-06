package com.hypaintbrush.app.helper;

import com.hypaintbrush.app.entity.EventMessage;

import org.greenrobot.eventbus.EventBus;

/**
 * EventBusUtils
 */
public class EventBusUtils {
    public static void register(Object subscribe) {
        EventBus.getDefault().register(subscribe);
    }

    public static boolean isRegist(Object subscribe) {
        return EventBus.getDefault().isRegistered(subscribe);
    }

    public static void unregister(Object subscribe) {
        EventBus.getDefault().unregister(subscribe);
    }

    public static void post(EventMessage event) {
        EventBus.getDefault().post(event);
    }

    public static void postSticky(EventMessage stickyEvent) {
        EventBus.getDefault().postSticky(stickyEvent);
    }
}
