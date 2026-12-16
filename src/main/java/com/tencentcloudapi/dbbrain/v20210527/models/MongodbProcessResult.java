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
package com.tencentcloudapi.dbbrain.v20210527.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MongodbProcessResult extends AbstractModel {

    /**
    * <p>会话列表数据。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProcessList")
    @Expose
    private MongoDBProcessList ProcessList;

    /**
     * Get <p>会话列表数据。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProcessList <p>会话列表数据。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MongoDBProcessList getProcessList() {
        return this.ProcessList;
    }

    /**
     * Set <p>会话列表数据。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProcessList <p>会话列表数据。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProcessList(MongoDBProcessList ProcessList) {
        this.ProcessList = ProcessList;
    }

    public MongodbProcessResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MongodbProcessResult(MongodbProcessResult source) {
        if (source.ProcessList != null) {
            this.ProcessList = new MongoDBProcessList(source.ProcessList);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "ProcessList.", this.ProcessList);

    }
}

