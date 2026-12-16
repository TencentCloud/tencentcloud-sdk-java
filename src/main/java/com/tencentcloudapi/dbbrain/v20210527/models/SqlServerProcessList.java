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

public class SqlServerProcessList extends AbstractModel {

    /**
    * <p>列名字段。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Names")
    @Expose
    private String [] Names;

    /**
    * <p>接口返回数据详情。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Data")
    @Expose
    private SqlServerProcessItem [] Data;

    /**
     * Get <p>列名字段。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Names <p>列名字段。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getNames() {
        return this.Names;
    }

    /**
     * Set <p>列名字段。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Names <p>列名字段。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNames(String [] Names) {
        this.Names = Names;
    }

    /**
     * Get <p>接口返回数据详情。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Data <p>接口返回数据详情。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SqlServerProcessItem [] getData() {
        return this.Data;
    }

    /**
     * Set <p>接口返回数据详情。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Data <p>接口返回数据详情。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setData(SqlServerProcessItem [] Data) {
        this.Data = Data;
    }

    public SqlServerProcessList() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SqlServerProcessList(SqlServerProcessList source) {
        if (source.Names != null) {
            this.Names = new String[source.Names.length];
            for (int i = 0; i < source.Names.length; i++) {
                this.Names[i] = new String(source.Names[i]);
            }
        }
        if (source.Data != null) {
            this.Data = new SqlServerProcessItem[source.Data.length];
            for (int i = 0; i < source.Data.length; i++) {
                this.Data[i] = new SqlServerProcessItem(source.Data[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "Names.", this.Names);
        this.setParamArrayObj(map, prefix + "Data.", this.Data);

    }
}

