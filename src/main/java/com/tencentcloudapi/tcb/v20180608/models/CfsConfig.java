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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CfsConfig extends AbstractModel {

    /**
    * <p>文件系统配置列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CfsInsList")
    @Expose
    private CfsIns [] CfsInsList;

    /**
     * Get <p>文件系统配置列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CfsInsList <p>文件系统配置列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CfsIns [] getCfsInsList() {
        return this.CfsInsList;
    }

    /**
     * Set <p>文件系统配置列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CfsInsList <p>文件系统配置列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCfsInsList(CfsIns [] CfsInsList) {
        this.CfsInsList = CfsInsList;
    }

    public CfsConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CfsConfig(CfsConfig source) {
        if (source.CfsInsList != null) {
            this.CfsInsList = new CfsIns[source.CfsInsList.length];
            for (int i = 0; i < source.CfsInsList.length; i++) {
                this.CfsInsList[i] = new CfsIns(source.CfsInsList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "CfsInsList.", this.CfsInsList);

    }
}

