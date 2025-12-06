package com.allesplayer.library.http.request;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.allesplayer.library.http.model.HttpMethod;

/**
 *   Delete 请求该用 Url 还是 Body 来传递参数：
 *             https://stackoverflow.com/questions/299628/is-an-entity-body-allowed-for-an-http-delete-request
 */
public final class DeleteBodyRequest extends BodyRequest<DeleteBodyRequest> {

    public DeleteBodyRequest(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
    }

    @NonNull
    @Override
    public String getRequestMethod() {
        return HttpMethod.DELETE.toString();
    }
}