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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class KafkaTopicItem extends AbstractModel {

    /**
    * Topic ID。
    */
    @SerializedName("TopicId")
    @Expose
    private String TopicId;

    /**
    * Topic 名称。
    */
    @SerializedName("TopicName")
    @Expose
    private String TopicName;

    /**
     * Get Topic ID。 
     * @return TopicId Topic ID。
     */
    public String getTopicId() {
        return this.TopicId;
    }

    /**
     * Set Topic ID。
     * @param TopicId Topic ID。
     */
    public void setTopicId(String TopicId) {
        this.TopicId = TopicId;
    }

    /**
     * Get Topic 名称。 
     * @return TopicName Topic 名称。
     */
    public String getTopicName() {
        return this.TopicName;
    }

    /**
     * Set Topic 名称。
     * @param TopicName Topic 名称。
     */
    public void setTopicName(String TopicName) {
        this.TopicName = TopicName;
    }

    public KafkaTopicItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public KafkaTopicItem(KafkaTopicItem source) {
        if (source.TopicId != null) {
            this.TopicId = new String(source.TopicId);
        }
        if (source.TopicName != null) {
            this.TopicName = new String(source.TopicName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TopicId", this.TopicId);
        this.setParamSimple(map, prefix + "TopicName", this.TopicName);

    }
}

