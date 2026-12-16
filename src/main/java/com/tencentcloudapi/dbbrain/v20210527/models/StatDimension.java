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

public class StatDimension extends AbstractModel {

    /**
    * <p>维度名称，目前仅支持：SqlTag。</p>
    */
    @SerializedName("Dimension")
    @Expose
    private String Dimension;

    /**
    * <p>SQL 标签过滤与统计信息。示例：[&quot;p=position&quot;,&quot;c=idCard&quot;]。</p>
    */
    @SerializedName("Data")
    @Expose
    private String [] Data;

    /**
     * Get <p>维度名称，目前仅支持：SqlTag。</p> 
     * @return Dimension <p>维度名称，目前仅支持：SqlTag。</p>
     */
    public String getDimension() {
        return this.Dimension;
    }

    /**
     * Set <p>维度名称，目前仅支持：SqlTag。</p>
     * @param Dimension <p>维度名称，目前仅支持：SqlTag。</p>
     */
    public void setDimension(String Dimension) {
        this.Dimension = Dimension;
    }

    /**
     * Get <p>SQL 标签过滤与统计信息。示例：[&quot;p=position&quot;,&quot;c=idCard&quot;]。</p> 
     * @return Data <p>SQL 标签过滤与统计信息。示例：[&quot;p=position&quot;,&quot;c=idCard&quot;]。</p>
     */
    public String [] getData() {
        return this.Data;
    }

    /**
     * Set <p>SQL 标签过滤与统计信息。示例：[&quot;p=position&quot;,&quot;c=idCard&quot;]。</p>
     * @param Data <p>SQL 标签过滤与统计信息。示例：[&quot;p=position&quot;,&quot;c=idCard&quot;]。</p>
     */
    public void setData(String [] Data) {
        this.Data = Data;
    }

    public StatDimension() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public StatDimension(StatDimension source) {
        if (source.Dimension != null) {
            this.Dimension = new String(source.Dimension);
        }
        if (source.Data != null) {
            this.Data = new String[source.Data.length];
            for (int i = 0; i < source.Data.length; i++) {
                this.Data[i] = new String(source.Data[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Dimension", this.Dimension);
        this.setParamArraySimple(map, prefix + "Data.", this.Data);

    }
}

