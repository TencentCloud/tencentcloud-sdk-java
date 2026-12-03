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

public class SimpleCFSConfig extends AbstractModel {

    /**
    * <p>cfs的实例的ID</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>存储的路径</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>评测集类型</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>评测集名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>本评测集使用时的推理参数</p>
    */
    @SerializedName("InferParam")
    @Expose
    private String InferParam;

    /**
    * <p>裁判模型打分代码环境变量</p>
    */
    @SerializedName("JudgingFrameworkEnvs")
    @Expose
    private EvaluationFrameworkEnv [] JudgingFrameworkEnvs;

    /**
    * <p>数据集-指标配置的ID（非内置评测集必传）</p>
    */
    @SerializedName("DatasetMetricsId")
    @Expose
    private String DatasetMetricsId;

    /**
    * <p>本数据集已配置的指标的指标名：后端返回用</p>
    */
    @SerializedName("MetricNames")
    @Expose
    private String [] MetricNames;

    /**
    * <p>COS物料</p>
    */
    @SerializedName("CosPathInfo")
    @Expose
    private CosPathInfo CosPathInfo;

    /**
    * <p>评测集包含推理结果的模型名称</p>
    */
    @SerializedName("InferredForModels")
    @Expose
    private String [] InferredForModels;

    /**
    * <p>自定义评测任务配置</p>
    */
    @SerializedName("CustomSpec")
    @Expose
    private EvaluationCustomSpec CustomSpec;

    /**
    * <p>待评测的文件名，为空默认为评测目录下所有文件</p>
    */
    @SerializedName("FileRelativePaths")
    @Expose
    private String [] FileRelativePaths;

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
    * GooseFSx 客户端集群 ID
    */
    @SerializedName("GooseFSxClientClusterId")
    @Expose
    private String GooseFSxClientClusterId;

    /**
    * CLS 日志数据拉取配置 【后端校验】Type = `CLS_LOG` 时必填；拉取结果保存到本 Input 的 CosPathInfo
    */
    @SerializedName("LogPullConfig")
    @Expose
    private LogPullConfig LogPullConfig;

    /**
    * CLS 日志数据拉取目标存储类型 【后端校验】Type = `CLS_LOG` 时必填
    */
    @SerializedName("LogPullTargetStorageType")
    @Expose
    private String LogPullTargetStorageType;

    /**
     * Get <p>cfs的实例的ID</p> 
     * @return Id <p>cfs的实例的ID</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>cfs的实例的ID</p>
     * @param Id <p>cfs的实例的ID</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>存储的路径</p> 
     * @return Path <p>存储的路径</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>存储的路径</p>
     * @param Path <p>存储的路径</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>评测集类型</p> 
     * @return Type <p>评测集类型</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>评测集类型</p>
     * @param Type <p>评测集类型</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>评测集名称</p> 
     * @return Name <p>评测集名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>评测集名称</p>
     * @param Name <p>评测集名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>本评测集使用时的推理参数</p> 
     * @return InferParam <p>本评测集使用时的推理参数</p>
     */
    public String getInferParam() {
        return this.InferParam;
    }

    /**
     * Set <p>本评测集使用时的推理参数</p>
     * @param InferParam <p>本评测集使用时的推理参数</p>
     */
    public void setInferParam(String InferParam) {
        this.InferParam = InferParam;
    }

    /**
     * Get <p>裁判模型打分代码环境变量</p> 
     * @return JudgingFrameworkEnvs <p>裁判模型打分代码环境变量</p>
     */
    public EvaluationFrameworkEnv [] getJudgingFrameworkEnvs() {
        return this.JudgingFrameworkEnvs;
    }

    /**
     * Set <p>裁判模型打分代码环境变量</p>
     * @param JudgingFrameworkEnvs <p>裁判模型打分代码环境变量</p>
     */
    public void setJudgingFrameworkEnvs(EvaluationFrameworkEnv [] JudgingFrameworkEnvs) {
        this.JudgingFrameworkEnvs = JudgingFrameworkEnvs;
    }

    /**
     * Get <p>数据集-指标配置的ID（非内置评测集必传）</p> 
     * @return DatasetMetricsId <p>数据集-指标配置的ID（非内置评测集必传）</p>
     */
    public String getDatasetMetricsId() {
        return this.DatasetMetricsId;
    }

    /**
     * Set <p>数据集-指标配置的ID（非内置评测集必传）</p>
     * @param DatasetMetricsId <p>数据集-指标配置的ID（非内置评测集必传）</p>
     */
    public void setDatasetMetricsId(String DatasetMetricsId) {
        this.DatasetMetricsId = DatasetMetricsId;
    }

    /**
     * Get <p>本数据集已配置的指标的指标名：后端返回用</p> 
     * @return MetricNames <p>本数据集已配置的指标的指标名：后端返回用</p>
     */
    public String [] getMetricNames() {
        return this.MetricNames;
    }

    /**
     * Set <p>本数据集已配置的指标的指标名：后端返回用</p>
     * @param MetricNames <p>本数据集已配置的指标的指标名：后端返回用</p>
     */
    public void setMetricNames(String [] MetricNames) {
        this.MetricNames = MetricNames;
    }

    /**
     * Get <p>COS物料</p> 
     * @return CosPathInfo <p>COS物料</p>
     */
    public CosPathInfo getCosPathInfo() {
        return this.CosPathInfo;
    }

    /**
     * Set <p>COS物料</p>
     * @param CosPathInfo <p>COS物料</p>
     */
    public void setCosPathInfo(CosPathInfo CosPathInfo) {
        this.CosPathInfo = CosPathInfo;
    }

    /**
     * Get <p>评测集包含推理结果的模型名称</p> 
     * @return InferredForModels <p>评测集包含推理结果的模型名称</p>
     */
    public String [] getInferredForModels() {
        return this.InferredForModels;
    }

    /**
     * Set <p>评测集包含推理结果的模型名称</p>
     * @param InferredForModels <p>评测集包含推理结果的模型名称</p>
     */
    public void setInferredForModels(String [] InferredForModels) {
        this.InferredForModels = InferredForModels;
    }

    /**
     * Get <p>自定义评测任务配置</p> 
     * @return CustomSpec <p>自定义评测任务配置</p>
     */
    public EvaluationCustomSpec getCustomSpec() {
        return this.CustomSpec;
    }

    /**
     * Set <p>自定义评测任务配置</p>
     * @param CustomSpec <p>自定义评测任务配置</p>
     */
    public void setCustomSpec(EvaluationCustomSpec CustomSpec) {
        this.CustomSpec = CustomSpec;
    }

    /**
     * Get <p>待评测的文件名，为空默认为评测目录下所有文件</p> 
     * @return FileRelativePaths <p>待评测的文件名，为空默认为评测目录下所有文件</p>
     */
    public String [] getFileRelativePaths() {
        return this.FileRelativePaths;
    }

    /**
     * Set <p>待评测的文件名，为空默认为评测目录下所有文件</p>
     * @param FileRelativePaths <p>待评测的文件名，为空默认为评测目录下所有文件</p>
     */
    public void setFileRelativePaths(String [] FileRelativePaths) {
        this.FileRelativePaths = FileRelativePaths;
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
     * Get GooseFSx 客户端集群 ID 
     * @return GooseFSxClientClusterId GooseFSx 客户端集群 ID
     */
    public String getGooseFSxClientClusterId() {
        return this.GooseFSxClientClusterId;
    }

    /**
     * Set GooseFSx 客户端集群 ID
     * @param GooseFSxClientClusterId GooseFSx 客户端集群 ID
     */
    public void setGooseFSxClientClusterId(String GooseFSxClientClusterId) {
        this.GooseFSxClientClusterId = GooseFSxClientClusterId;
    }

    /**
     * Get CLS 日志数据拉取配置 【后端校验】Type = `CLS_LOG` 时必填；拉取结果保存到本 Input 的 CosPathInfo 
     * @return LogPullConfig CLS 日志数据拉取配置 【后端校验】Type = `CLS_LOG` 时必填；拉取结果保存到本 Input 的 CosPathInfo
     */
    public LogPullConfig getLogPullConfig() {
        return this.LogPullConfig;
    }

    /**
     * Set CLS 日志数据拉取配置 【后端校验】Type = `CLS_LOG` 时必填；拉取结果保存到本 Input 的 CosPathInfo
     * @param LogPullConfig CLS 日志数据拉取配置 【后端校验】Type = `CLS_LOG` 时必填；拉取结果保存到本 Input 的 CosPathInfo
     */
    public void setLogPullConfig(LogPullConfig LogPullConfig) {
        this.LogPullConfig = LogPullConfig;
    }

    /**
     * Get CLS 日志数据拉取目标存储类型 【后端校验】Type = `CLS_LOG` 时必填 
     * @return LogPullTargetStorageType CLS 日志数据拉取目标存储类型 【后端校验】Type = `CLS_LOG` 时必填
     */
    public String getLogPullTargetStorageType() {
        return this.LogPullTargetStorageType;
    }

    /**
     * Set CLS 日志数据拉取目标存储类型 【后端校验】Type = `CLS_LOG` 时必填
     * @param LogPullTargetStorageType CLS 日志数据拉取目标存储类型 【后端校验】Type = `CLS_LOG` 时必填
     */
    public void setLogPullTargetStorageType(String LogPullTargetStorageType) {
        this.LogPullTargetStorageType = LogPullTargetStorageType;
    }

    public SimpleCFSConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SimpleCFSConfig(SimpleCFSConfig source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.InferParam != null) {
            this.InferParam = new String(source.InferParam);
        }
        if (source.JudgingFrameworkEnvs != null) {
            this.JudgingFrameworkEnvs = new EvaluationFrameworkEnv[source.JudgingFrameworkEnvs.length];
            for (int i = 0; i < source.JudgingFrameworkEnvs.length; i++) {
                this.JudgingFrameworkEnvs[i] = new EvaluationFrameworkEnv(source.JudgingFrameworkEnvs[i]);
            }
        }
        if (source.DatasetMetricsId != null) {
            this.DatasetMetricsId = new String(source.DatasetMetricsId);
        }
        if (source.MetricNames != null) {
            this.MetricNames = new String[source.MetricNames.length];
            for (int i = 0; i < source.MetricNames.length; i++) {
                this.MetricNames[i] = new String(source.MetricNames[i]);
            }
        }
        if (source.CosPathInfo != null) {
            this.CosPathInfo = new CosPathInfo(source.CosPathInfo);
        }
        if (source.InferredForModels != null) {
            this.InferredForModels = new String[source.InferredForModels.length];
            for (int i = 0; i < source.InferredForModels.length; i++) {
                this.InferredForModels[i] = new String(source.InferredForModels[i]);
            }
        }
        if (source.CustomSpec != null) {
            this.CustomSpec = new EvaluationCustomSpec(source.CustomSpec);
        }
        if (source.FileRelativePaths != null) {
            this.FileRelativePaths = new String[source.FileRelativePaths.length];
            for (int i = 0; i < source.FileRelativePaths.length; i++) {
                this.FileRelativePaths[i] = new String(source.FileRelativePaths[i]);
            }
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
        if (source.LogPullConfig != null) {
            this.LogPullConfig = new LogPullConfig(source.LogPullConfig);
        }
        if (source.LogPullTargetStorageType != null) {
            this.LogPullTargetStorageType = new String(source.LogPullTargetStorageType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "InferParam", this.InferParam);
        this.setParamArrayObj(map, prefix + "JudgingFrameworkEnvs.", this.JudgingFrameworkEnvs);
        this.setParamSimple(map, prefix + "DatasetMetricsId", this.DatasetMetricsId);
        this.setParamArraySimple(map, prefix + "MetricNames.", this.MetricNames);
        this.setParamObj(map, prefix + "CosPathInfo.", this.CosPathInfo);
        this.setParamArraySimple(map, prefix + "InferredForModels.", this.InferredForModels);
        this.setParamObj(map, prefix + "CustomSpec.", this.CustomSpec);
        this.setParamArraySimple(map, prefix + "FileRelativePaths.", this.FileRelativePaths);
        this.setParamObj(map, prefix + "GooseFSSource.", this.GooseFSSource);
        this.setParamObj(map, prefix + "GooseFSx.", this.GooseFSx);
        this.setParamSimple(map, prefix + "GooseFSxClientClusterId", this.GooseFSxClientClusterId);
        this.setParamObj(map, prefix + "LogPullConfig.", this.LogPullConfig);
        this.setParamSimple(map, prefix + "LogPullTargetStorageType", this.LogPullTargetStorageType);

    }
}

