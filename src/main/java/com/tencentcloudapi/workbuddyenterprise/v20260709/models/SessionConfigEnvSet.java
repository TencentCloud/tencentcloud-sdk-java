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
package com.tencentcloudapi.workbuddyenterprise.v20260709.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SessionConfigEnvSet extends AbstractModel {

    /**
    * append（默认）| override；env 仅同 key 覆盖
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * 环境变量条目列表；缺省=不动，[]=按 mode 执行
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Items")
    @Expose
    private SessionConfigEnv [] Items;

    /**
     * Get append（默认）| override；env 仅同 key 覆盖
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Mode append（默认）| override；env 仅同 key 覆盖
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set append（默认）| override；env 仅同 key 覆盖
注意：此字段可能返回 null，表示取不到有效值。
     * @param Mode append（默认）| override；env 仅同 key 覆盖
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get 环境变量条目列表；缺省=不动，[]=按 mode 执行
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Items 环境变量条目列表；缺省=不动，[]=按 mode 执行
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SessionConfigEnv [] getItems() {
        return this.Items;
    }

    /**
     * Set 环境变量条目列表；缺省=不动，[]=按 mode 执行
注意：此字段可能返回 null，表示取不到有效值。
     * @param Items 环境变量条目列表；缺省=不动，[]=按 mode 执行
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setItems(SessionConfigEnv [] Items) {
        this.Items = Items;
    }

    public SessionConfigEnvSet() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SessionConfigEnvSet(SessionConfigEnvSet source) {
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.Items != null) {
            this.Items = new SessionConfigEnv[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new SessionConfigEnv(source.Items[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);

    }
}

