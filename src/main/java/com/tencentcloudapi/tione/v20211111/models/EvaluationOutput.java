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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EvaluationOutput extends AbstractModel {

    /**
    * <p>输出配置的类型，例如<br>&quot;&quot;: CFS<br>&quot;PUBLIC_DATA_SOURCE&quot;: 数据源<br>&quot;GOOSEFSX&quot;: GooseFSx<br>&quot;COS&quot;: COS</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>相关输出底层配置的ID</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>相关输出底层配置的路径</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>当Type填COS时，填写本字段</p>
    */
    @SerializedName("CosPathInfo")
    @Expose
    private CosPathInfo CosPathInfo;

    /**
    * <p>GooseFS配置</p>
    */
    @SerializedName("GooseFSSource")
    @Expose
    private GooseFS GooseFSSource;

    /**
    * GooseFSx 配置
    */
    @SerializedName("GooseFSx")
    @Expose
    private GooseFSx GooseFSx;

    /**
    * GooseFSx 客户端集群 ID，输出到公有数据源且底层为 GooseFSx 时填写
    */
    @SerializedName("GooseFSxClientClusterId")
    @Expose
    private String GooseFSxClientClusterId;

    /**
     * Get <p>输出配置的类型，例如<br>&quot;&quot;: CFS<br>&quot;PUBLIC_DATA_SOURCE&quot;: 数据源<br>&quot;GOOSEFSX&quot;: GooseFSx<br>&quot;COS&quot;: COS</p> 
     * @return Type <p>输出配置的类型，例如<br>&quot;&quot;: CFS<br>&quot;PUBLIC_DATA_SOURCE&quot;: 数据源<br>&quot;GOOSEFSX&quot;: GooseFSx<br>&quot;COS&quot;: COS</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>输出配置的类型，例如<br>&quot;&quot;: CFS<br>&quot;PUBLIC_DATA_SOURCE&quot;: 数据源<br>&quot;GOOSEFSX&quot;: GooseFSx<br>&quot;COS&quot;: COS</p>
     * @param Type <p>输出配置的类型，例如<br>&quot;&quot;: CFS<br>&quot;PUBLIC_DATA_SOURCE&quot;: 数据源<br>&quot;GOOSEFSX&quot;: GooseFSx<br>&quot;COS&quot;: COS</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>相关输出底层配置的ID</p> 
     * @return Id <p>相关输出底层配置的ID</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>相关输出底层配置的ID</p>
     * @param Id <p>相关输出底层配置的ID</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>相关输出底层配置的路径</p> 
     * @return Path <p>相关输出底层配置的路径</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>相关输出底层配置的路径</p>
     * @param Path <p>相关输出底层配置的路径</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>当Type填COS时，填写本字段</p> 
     * @return CosPathInfo <p>当Type填COS时，填写本字段</p>
     */
    public CosPathInfo getCosPathInfo() {
        return this.CosPathInfo;
    }

    /**
     * Set <p>当Type填COS时，填写本字段</p>
     * @param CosPathInfo <p>当Type填COS时，填写本字段</p>
     */
    public void setCosPathInfo(CosPathInfo CosPathInfo) {
        this.CosPathInfo = CosPathInfo;
    }

    /**
     * Get <p>GooseFS配置</p> 
     * @return GooseFSSource <p>GooseFS配置</p>
     */
    public GooseFS getGooseFSSource() {
        return this.GooseFSSource;
    }

    /**
     * Set <p>GooseFS配置</p>
     * @param GooseFSSource <p>GooseFS配置</p>
     */
    public void setGooseFSSource(GooseFS GooseFSSource) {
        this.GooseFSSource = GooseFSSource;
    }

    /**
     * Get GooseFSx 配置 
     * @return GooseFSx GooseFSx 配置
     */
    public GooseFSx getGooseFSx() {
        return this.GooseFSx;
    }

    /**
     * Set GooseFSx 配置
     * @param GooseFSx GooseFSx 配置
     */
    public void setGooseFSx(GooseFSx GooseFSx) {
        this.GooseFSx = GooseFSx;
    }

    /**
     * Get GooseFSx 客户端集群 ID，输出到公有数据源且底层为 GooseFSx 时填写 
     * @return GooseFSxClientClusterId GooseFSx 客户端集群 ID，输出到公有数据源且底层为 GooseFSx 时填写
     */
    public String getGooseFSxClientClusterId() {
        return this.GooseFSxClientClusterId;
    }

    /**
     * Set GooseFSx 客户端集群 ID，输出到公有数据源且底层为 GooseFSx 时填写
     * @param GooseFSxClientClusterId GooseFSx 客户端集群 ID，输出到公有数据源且底层为 GooseFSx 时填写
     */
    public void setGooseFSxClientClusterId(String GooseFSxClientClusterId) {
        this.GooseFSxClientClusterId = GooseFSxClientClusterId;
    }

    public EvaluationOutput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationOutput(EvaluationOutput source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.CosPathInfo != null) {
            this.CosPathInfo = new CosPathInfo(source.CosPathInfo);
        }
        if (source.GooseFSSource != null) {
            this.GooseFSSource = new GooseFS(source.GooseFSSource);
        }
        if (source.GooseFSx != null) {
            this.GooseFSx = new GooseFSx(source.GooseFSx);
        }
        if (source.GooseFSxClientClusterId != null) {
            this.GooseFSxClientClusterId = new String(source.GooseFSxClientClusterId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamObj(map, prefix + "CosPathInfo.", this.CosPathInfo);
        this.setParamObj(map, prefix + "GooseFSSource.", this.GooseFSSource);
        this.setParamObj(map, prefix + "GooseFSx.", this.GooseFSx);
        this.setParamSimple(map, prefix + "GooseFSxClientClusterId", this.GooseFSxClientClusterId);

    }
}

