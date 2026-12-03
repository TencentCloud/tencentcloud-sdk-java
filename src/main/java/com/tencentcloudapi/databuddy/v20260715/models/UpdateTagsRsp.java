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

public class UpdateTagsRsp extends AbstractModel {

    /**
    * 响应消息
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * 受影响的标签ID列表
    */
    @SerializedName("TagIds")
    @Expose
    private String [] TagIds;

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
     * Get 受影响的标签ID列表 
     * @return TagIds 受影响的标签ID列表
     */
    public String [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set 受影响的标签ID列表
     * @param TagIds 受影响的标签ID列表
     */
    public void setTagIds(String [] TagIds) {
        this.TagIds = TagIds;
    }

    public UpdateTagsRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateTagsRsp(UpdateTagsRsp source) {
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.TagIds != null) {
            this.TagIds = new String[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new String(source.TagIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);

    }
}

