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

public class EvaluationMountSpec extends AbstractModel {

    /**
    * <p>挂载路径</p>
    */
    @SerializedName("MappingPath")
    @Expose
    private String MappingPath;

    /**
    * <p>类型</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>数据源</p>
    */
    @SerializedName("PublicDataSource")
    @Expose
    private PublicDataSourceFS PublicDataSource;

    /**
    * <p>GooseFSx配置</p>
    */
    @SerializedName("GooseFSx")
    @Expose
    private GooseFSx GooseFSx;

    /**
    * <p>数据集配置</p>
    */
    @SerializedName("PublicDataset")
    @Expose
    private DataSetConfig PublicDataset;

    /**
    * <p>COS配置</p>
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
    * <p>用于 PublicDataset 和 PublicDataSource 中底层为 GooseFSx 的情况</p>
    */
    @SerializedName("GooseFSxClientClusterId")
    @Expose
    private String GooseFSxClientClusterId;

    /**
    * <p>是否只读</p>
    */
    @SerializedName("ReadOnly")
    @Expose
    private Boolean ReadOnly;

    /**
     * Get <p>挂载路径</p> 
     * @return MappingPath <p>挂载路径</p>
     */
    public String getMappingPath() {
        return this.MappingPath;
    }

    /**
     * Set <p>挂载路径</p>
     * @param MappingPath <p>挂载路径</p>
     */
    public void setMappingPath(String MappingPath) {
        this.MappingPath = MappingPath;
    }

    /**
     * Get <p>类型</p> 
     * @return Type <p>类型</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>类型</p>
     * @param Type <p>类型</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>数据源</p> 
     * @return PublicDataSource <p>数据源</p>
     */
    public PublicDataSourceFS getPublicDataSource() {
        return this.PublicDataSource;
    }

    /**
     * Set <p>数据源</p>
     * @param PublicDataSource <p>数据源</p>
     */
    public void setPublicDataSource(PublicDataSourceFS PublicDataSource) {
        this.PublicDataSource = PublicDataSource;
    }

    /**
     * Get <p>GooseFSx配置</p> 
     * @return GooseFSx <p>GooseFSx配置</p>
     */
    public GooseFSx getGooseFSx() {
        return this.GooseFSx;
    }

    /**
     * Set <p>GooseFSx配置</p>
     * @param GooseFSx <p>GooseFSx配置</p>
     */
    public void setGooseFSx(GooseFSx GooseFSx) {
        this.GooseFSx = GooseFSx;
    }

    /**
     * Get <p>数据集配置</p> 
     * @return PublicDataset <p>数据集配置</p>
     */
    public DataSetConfig getPublicDataset() {
        return this.PublicDataset;
    }

    /**
     * Set <p>数据集配置</p>
     * @param PublicDataset <p>数据集配置</p>
     */
    public void setPublicDataset(DataSetConfig PublicDataset) {
        this.PublicDataset = PublicDataset;
    }

    /**
     * Get <p>COS配置</p> 
     * @return CosPathInfo <p>COS配置</p>
     */
    public CosPathInfo getCosPathInfo() {
        return this.CosPathInfo;
    }

    /**
     * Set <p>COS配置</p>
     * @param CosPathInfo <p>COS配置</p>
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
     * Get <p>用于 PublicDataset 和 PublicDataSource 中底层为 GooseFSx 的情况</p> 
     * @return GooseFSxClientClusterId <p>用于 PublicDataset 和 PublicDataSource 中底层为 GooseFSx 的情况</p>
     */
    public String getGooseFSxClientClusterId() {
        return this.GooseFSxClientClusterId;
    }

    /**
     * Set <p>用于 PublicDataset 和 PublicDataSource 中底层为 GooseFSx 的情况</p>
     * @param GooseFSxClientClusterId <p>用于 PublicDataset 和 PublicDataSource 中底层为 GooseFSx 的情况</p>
     */
    public void setGooseFSxClientClusterId(String GooseFSxClientClusterId) {
        this.GooseFSxClientClusterId = GooseFSxClientClusterId;
    }

    /**
     * Get <p>是否只读</p> 
     * @return ReadOnly <p>是否只读</p>
     */
    public Boolean getReadOnly() {
        return this.ReadOnly;
    }

    /**
     * Set <p>是否只读</p>
     * @param ReadOnly <p>是否只读</p>
     */
    public void setReadOnly(Boolean ReadOnly) {
        this.ReadOnly = ReadOnly;
    }

    public EvaluationMountSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationMountSpec(EvaluationMountSpec source) {
        if (source.MappingPath != null) {
            this.MappingPath = new String(source.MappingPath);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.PublicDataSource != null) {
            this.PublicDataSource = new PublicDataSourceFS(source.PublicDataSource);
        }
        if (source.GooseFSx != null) {
            this.GooseFSx = new GooseFSx(source.GooseFSx);
        }
        if (source.PublicDataset != null) {
            this.PublicDataset = new DataSetConfig(source.PublicDataset);
        }
        if (source.CosPathInfo != null) {
            this.CosPathInfo = new CosPathInfo(source.CosPathInfo);
        }
        if (source.GooseFSSource != null) {
            this.GooseFSSource = new GooseFS(source.GooseFSSource);
        }
        if (source.GooseFSxClientClusterId != null) {
            this.GooseFSxClientClusterId = new String(source.GooseFSxClientClusterId);
        }
        if (source.ReadOnly != null) {
            this.ReadOnly = new Boolean(source.ReadOnly);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MappingPath", this.MappingPath);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamObj(map, prefix + "PublicDataSource.", this.PublicDataSource);
        this.setParamObj(map, prefix + "GooseFSx.", this.GooseFSx);
        this.setParamObj(map, prefix + "PublicDataset.", this.PublicDataset);
        this.setParamObj(map, prefix + "CosPathInfo.", this.CosPathInfo);
        this.setParamObj(map, prefix + "GooseFSSource.", this.GooseFSSource);
        this.setParamSimple(map, prefix + "GooseFSxClientClusterId", this.GooseFSxClientClusterId);
        this.setParamSimple(map, prefix + "ReadOnly", this.ReadOnly);

    }
}

