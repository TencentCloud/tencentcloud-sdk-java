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
package com.tencentcloudapi.nexa.v20260713.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeInstanceConnectionResponse extends AbstractModel {

    /**
    * <p>Nexa 引擎连接端点。Nexa 引擎按固定顺序返回 4 个连接端点。默认连接端点随实例创建开通；其余端点默认未开启，状态（Status）为 closed，连接地址（Address）为空。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Nexa")
    @Expose
    private ConnectionEndpoint [] Nexa;

    /**
    * <p>Search 引擎连接端点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Search")
    @Expose
    private ConnectionEndpoint [] Search;

    /**
    * <p>Analysis 引擎连接端点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Analysis")
    @Expose
    private ConnectionEndpoint [] Analysis;

    /**
    * <p>宽表引擎 连接端点。宽表引擎未启用或尚未建成时，返回空数组。连接开通中会返回一个端点，但连接地址（Address）为空；连接开通后，该端点会提供用于读写宽表数据的连接地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("WideTable")
    @Expose
    private ConnectionEndpoint [] WideTable;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>Nexa 引擎连接端点。Nexa 引擎按固定顺序返回 4 个连接端点。默认连接端点随实例创建开通；其余端点默认未开启，状态（Status）为 closed，连接地址（Address）为空。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Nexa <p>Nexa 引擎连接端点。Nexa 引擎按固定顺序返回 4 个连接端点。默认连接端点随实例创建开通；其余端点默认未开启，状态（Status）为 closed，连接地址（Address）为空。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ConnectionEndpoint [] getNexa() {
        return this.Nexa;
    }

    /**
     * Set <p>Nexa 引擎连接端点。Nexa 引擎按固定顺序返回 4 个连接端点。默认连接端点随实例创建开通；其余端点默认未开启，状态（Status）为 closed，连接地址（Address）为空。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Nexa <p>Nexa 引擎连接端点。Nexa 引擎按固定顺序返回 4 个连接端点。默认连接端点随实例创建开通；其余端点默认未开启，状态（Status）为 closed，连接地址（Address）为空。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNexa(ConnectionEndpoint [] Nexa) {
        this.Nexa = Nexa;
    }

    /**
     * Get <p>Search 引擎连接端点列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Search <p>Search 引擎连接端点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ConnectionEndpoint [] getSearch() {
        return this.Search;
    }

    /**
     * Set <p>Search 引擎连接端点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Search <p>Search 引擎连接端点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSearch(ConnectionEndpoint [] Search) {
        this.Search = Search;
    }

    /**
     * Get <p>Analysis 引擎连接端点列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Analysis <p>Analysis 引擎连接端点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ConnectionEndpoint [] getAnalysis() {
        return this.Analysis;
    }

    /**
     * Set <p>Analysis 引擎连接端点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Analysis <p>Analysis 引擎连接端点列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAnalysis(ConnectionEndpoint [] Analysis) {
        this.Analysis = Analysis;
    }

    /**
     * Get <p>宽表引擎 连接端点。宽表引擎未启用或尚未建成时，返回空数组。连接开通中会返回一个端点，但连接地址（Address）为空；连接开通后，该端点会提供用于读写宽表数据的连接地址。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return WideTable <p>宽表引擎 连接端点。宽表引擎未启用或尚未建成时，返回空数组。连接开通中会返回一个端点，但连接地址（Address）为空；连接开通后，该端点会提供用于读写宽表数据的连接地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ConnectionEndpoint [] getWideTable() {
        return this.WideTable;
    }

    /**
     * Set <p>宽表引擎 连接端点。宽表引擎未启用或尚未建成时，返回空数组。连接开通中会返回一个端点，但连接地址（Address）为空；连接开通后，该端点会提供用于读写宽表数据的连接地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param WideTable <p>宽表引擎 连接端点。宽表引擎未启用或尚未建成时，返回空数组。连接开通中会返回一个端点，但连接地址（Address）为空；连接开通后，该端点会提供用于读写宽表数据的连接地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setWideTable(ConnectionEndpoint [] WideTable) {
        this.WideTable = WideTable;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeInstanceConnectionResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeInstanceConnectionResponse(DescribeInstanceConnectionResponse source) {
        if (source.Nexa != null) {
            this.Nexa = new ConnectionEndpoint[source.Nexa.length];
            for (int i = 0; i < source.Nexa.length; i++) {
                this.Nexa[i] = new ConnectionEndpoint(source.Nexa[i]);
            }
        }
        if (source.Search != null) {
            this.Search = new ConnectionEndpoint[source.Search.length];
            for (int i = 0; i < source.Search.length; i++) {
                this.Search[i] = new ConnectionEndpoint(source.Search[i]);
            }
        }
        if (source.Analysis != null) {
            this.Analysis = new ConnectionEndpoint[source.Analysis.length];
            for (int i = 0; i < source.Analysis.length; i++) {
                this.Analysis[i] = new ConnectionEndpoint(source.Analysis[i]);
            }
        }
        if (source.WideTable != null) {
            this.WideTable = new ConnectionEndpoint[source.WideTable.length];
            for (int i = 0; i < source.WideTable.length; i++) {
                this.WideTable[i] = new ConnectionEndpoint(source.WideTable[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Nexa.", this.Nexa);
        this.setParamArrayObj(map, prefix + "Search.", this.Search);
        this.setParamArrayObj(map, prefix + "Analysis.", this.Analysis);
        this.setParamArrayObj(map, prefix + "WideTable.", this.WideTable);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

