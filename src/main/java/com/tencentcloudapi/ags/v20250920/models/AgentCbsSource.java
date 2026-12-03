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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AgentCbsSource extends AbstractModel {

    /**
    * <p>AgentCbs 数据盘容量</p>
    */
    @SerializedName("Capacity")
    @Expose
    private String Capacity;

    /**
     * Get <p>AgentCbs 数据盘容量</p> 
     * @return Capacity <p>AgentCbs 数据盘容量</p>
     */
    public String getCapacity() {
        return this.Capacity;
    }

    /**
     * Set <p>AgentCbs 数据盘容量</p>
     * @param Capacity <p>AgentCbs 数据盘容量</p>
     */
    public void setCapacity(String Capacity) {
        this.Capacity = Capacity;
    }

    public AgentCbsSource() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AgentCbsSource(AgentCbsSource source) {
        if (source.Capacity != null) {
            this.Capacity = new String(source.Capacity);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Capacity", this.Capacity);

    }
}

