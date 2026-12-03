/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GetTagsRsp extends AbstractModel {

    /**
    * 响应消息
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * 标签信息结果列表，与请求 QueryItems 保持顺序对应
    */
    @SerializedName("Items")
    @Expose
    private TagInfoResult [] Items;

    /**
     * Get 响应消息 
     * @return Message 响应消息
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set 响应消息
     * @param Message 响应消息
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get 标签信息结果列表，与请求 QueryItems 保持顺序对应 
     * @return Items 标签信息结果列表，与请求 QueryItems 保持顺序对应
     */
    public TagInfoResult [] getItems() {
        return this.Items;
    }

    /**
     * Set 标签信息结果列表，与请求 QueryItems 保持顺序对应
     * @param Items 标签信息结果列表，与请求 QueryItems 保持顺序对应
     */
    public void setItems(TagInfoResult [] Items) {
        this.Items = Items;
    }

    public GetTagsRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetTagsRsp(GetTagsRsp source) {
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.Items != null) {
            this.Items = new TagInfoResult[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new TagInfoResult(source.Items[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);

    }
}

