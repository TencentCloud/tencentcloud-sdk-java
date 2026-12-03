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

public class EvalModel extends AbstractModel {

    /**
    * <p>模型通过CFS路径指定</p>
    */
    @SerializedName("ModelCFSConfig")
    @Expose
    private SimpleCFSConfig ModelCFSConfig;

    /**
    * <p>内置大模型</p>
    */
    @SerializedName("PublicAlgo")
    @Expose
    private PublicAlgo PublicAlgo;

    /**
    * <p>推理超参</p>
    */
    @SerializedName("InferParam")
    @Expose
    private String InferParam;

    /**
    * <p>推理服务启动参数</p>
    */
    @SerializedName("ModelServiceCommand")
    @Expose
    private String ModelServiceCommand;

    /**
    * <p>推理服务环境变量</p>
    */
    @SerializedName("ModelServiceEnvs")
    @Expose
    private EvaluationModelServiceEnv [] ModelServiceEnvs;

    /**
    * <p>评测脚本环境变量</p>
    */
    @SerializedName("EvaluationFrameworkEnvs")
    @Expose
    private EvaluationFrameworkEnv [] EvaluationFrameworkEnvs;

    /**
    * <p>评测 system prompt</p>
    */
    @SerializedName("SystemPrompt")
    @Expose
    private String SystemPrompt;

    /**
    * <p>模型名称（如果有）</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>模型服务调用信息</p>
    */
    @SerializedName("ModelServiceAPIInfo")
    @Expose
    private ModelServiceAPIInfo ModelServiceAPIInfo;

    /**
    * <p>第三方API调用信息</p>
    */
    @SerializedName("ThirdPartyAPIInfo")
    @Expose
    private ThirdPartyAPIInfo ThirdPartyAPIInfo;

    /**
    * <p>数据源</p>
    */
    @SerializedName("PublicDataSource")
    @Expose
    private PublicDataSourceFS PublicDataSource;

    /**
    * <p>GooseFSx文件系统配置</p>
    */
    @SerializedName("GooseFSx")
    @Expose
    private GooseFSx GooseFSx;

    /**
    * <p>COS物料</p>
    */
    @SerializedName("CosPathInfo")
    @Expose
    private CosPathInfo CosPathInfo;

    /**
    * <p>评测集中推理结果作为模型的输出</p>
    */
    @SerializedName("InferredResultsAsModel")
    @Expose
    private InferredResultsAsModel InferredResultsAsModel;

    /**
    * <p>指标复用的配置</p>
    */
    @SerializedName("MetricsReuseSpecs")
    @Expose
    private MetricsReuseSpec [] MetricsReuseSpecs;

    /**
    * <p>推理服务的镜像</p>
    */
    @SerializedName("ModelServiceImageInfo")
    @Expose
    private ImageInfo ModelServiceImageInfo;

    /**
    * <p>GooseFS配置</p>
    */
    @SerializedName("GooseFSSource")
    @Expose
    private GooseFS GooseFSSource;

    /**
    * 本模型在本次评测中关联的基线标准 ID；填写时校验基线是否存在
    */
    @SerializedName("BaselineIdList")
    @Expose
    private String [] BaselineIdList;

    /**
    * 供应商名称；MANAGED 模式可不传，由后端从配置覆盖
    */
    @SerializedName("SupplierName")
    @Expose
    private String SupplierName;

    /**
    * GooseFSx 客户端集群 ID；PublicDataSource 底层为 GooseFSx 时填写，与训练保持一致
    */
    @SerializedName("GooseFSxClientClusterId")
    @Expose
    private String GooseFSxClientClusterId;

    /**
    * 模型版本；历史数据和非页面调用允许为空
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * 模型卡型；历史数据和非页面调用允许为空
    */
    @SerializedName("GPUType")
    @Expose
    private String GPUType;

    /**
    * 模型信息来源；空字符串兼容历史调用；MANAGED 仅支持效果评测和性能评测
    */
    @SerializedName("ModelSource")
    @Expose
    private String ModelSource;

    /**
    * 配置管理中的模型 ID；MANAGED 时与 SupplierId 同时必填
    */
    @SerializedName("EvaluationModelInfoId")
    @Expose
    private String EvaluationModelInfoId;

    /**
    * 配置管理中的供应商 ID；MANAGED 时与 EvaluationModelInfoId 同时必填 MANAGED 模式下，后端使用配置覆盖 Name、Version、GPUType、SupplierName 和 ThirdPartyAPIInfo
    */
    @SerializedName("SupplierId")
    @Expose
    private String SupplierId;

    /**
     * Get <p>模型通过CFS路径指定</p> 
     * @return ModelCFSConfig <p>模型通过CFS路径指定</p>
     */
    public SimpleCFSConfig getModelCFSConfig() {
        return this.ModelCFSConfig;
    }

    /**
     * Set <p>模型通过CFS路径指定</p>
     * @param ModelCFSConfig <p>模型通过CFS路径指定</p>
     */
    public void setModelCFSConfig(SimpleCFSConfig ModelCFSConfig) {
        this.ModelCFSConfig = ModelCFSConfig;
    }

    /**
     * Get <p>内置大模型</p> 
     * @return PublicAlgo <p>内置大模型</p>
     */
    public PublicAlgo getPublicAlgo() {
        return this.PublicAlgo;
    }

    /**
     * Set <p>内置大模型</p>
     * @param PublicAlgo <p>内置大模型</p>
     */
    public void setPublicAlgo(PublicAlgo PublicAlgo) {
        this.PublicAlgo = PublicAlgo;
    }

    /**
     * Get <p>推理超参</p> 
     * @return InferParam <p>推理超参</p>
     */
    public String getInferParam() {
        return this.InferParam;
    }

    /**
     * Set <p>推理超参</p>
     * @param InferParam <p>推理超参</p>
     */
    public void setInferParam(String InferParam) {
        this.InferParam = InferParam;
    }

    /**
     * Get <p>推理服务启动参数</p> 
     * @return ModelServiceCommand <p>推理服务启动参数</p>
     */
    public String getModelServiceCommand() {
        return this.ModelServiceCommand;
    }

    /**
     * Set <p>推理服务启动参数</p>
     * @param ModelServiceCommand <p>推理服务启动参数</p>
     */
    public void setModelServiceCommand(String ModelServiceCommand) {
        this.ModelServiceCommand = ModelServiceCommand;
    }

    /**
     * Get <p>推理服务环境变量</p> 
     * @return ModelServiceEnvs <p>推理服务环境变量</p>
     */
    public EvaluationModelServiceEnv [] getModelServiceEnvs() {
        return this.ModelServiceEnvs;
    }

    /**
     * Set <p>推理服务环境变量</p>
     * @param ModelServiceEnvs <p>推理服务环境变量</p>
     */
    public void setModelServiceEnvs(EvaluationModelServiceEnv [] ModelServiceEnvs) {
        this.ModelServiceEnvs = ModelServiceEnvs;
    }

    /**
     * Get <p>评测脚本环境变量</p> 
     * @return EvaluationFrameworkEnvs <p>评测脚本环境变量</p>
     */
    public EvaluationFrameworkEnv [] getEvaluationFrameworkEnvs() {
        return this.EvaluationFrameworkEnvs;
    }

    /**
     * Set <p>评测脚本环境变量</p>
     * @param EvaluationFrameworkEnvs <p>评测脚本环境变量</p>
     */
    public void setEvaluationFrameworkEnvs(EvaluationFrameworkEnv [] EvaluationFrameworkEnvs) {
        this.EvaluationFrameworkEnvs = EvaluationFrameworkEnvs;
    }

    /**
     * Get <p>评测 system prompt</p> 
     * @return SystemPrompt <p>评测 system prompt</p>
     */
    public String getSystemPrompt() {
        return this.SystemPrompt;
    }

    /**
     * Set <p>评测 system prompt</p>
     * @param SystemPrompt <p>评测 system prompt</p>
     */
    public void setSystemPrompt(String SystemPrompt) {
        this.SystemPrompt = SystemPrompt;
    }

    /**
     * Get <p>模型名称（如果有）</p> 
     * @return Name <p>模型名称（如果有）</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>模型名称（如果有）</p>
     * @param Name <p>模型名称（如果有）</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>模型服务调用信息</p> 
     * @return ModelServiceAPIInfo <p>模型服务调用信息</p>
     */
    public ModelServiceAPIInfo getModelServiceAPIInfo() {
        return this.ModelServiceAPIInfo;
    }

    /**
     * Set <p>模型服务调用信息</p>
     * @param ModelServiceAPIInfo <p>模型服务调用信息</p>
     */
    public void setModelServiceAPIInfo(ModelServiceAPIInfo ModelServiceAPIInfo) {
        this.ModelServiceAPIInfo = ModelServiceAPIInfo;
    }

    /**
     * Get <p>第三方API调用信息</p> 
     * @return ThirdPartyAPIInfo <p>第三方API调用信息</p>
     */
    public ThirdPartyAPIInfo getThirdPartyAPIInfo() {
        return this.ThirdPartyAPIInfo;
    }

    /**
     * Set <p>第三方API调用信息</p>
     * @param ThirdPartyAPIInfo <p>第三方API调用信息</p>
     */
    public void setThirdPartyAPIInfo(ThirdPartyAPIInfo ThirdPartyAPIInfo) {
        this.ThirdPartyAPIInfo = ThirdPartyAPIInfo;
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
     * Get <p>GooseFSx文件系统配置</p> 
     * @return GooseFSx <p>GooseFSx文件系统配置</p>
     */
    public GooseFSx getGooseFSx() {
        return this.GooseFSx;
    }

    /**
     * Set <p>GooseFSx文件系统配置</p>
     * @param GooseFSx <p>GooseFSx文件系统配置</p>
     */
    public void setGooseFSx(GooseFSx GooseFSx) {
        this.GooseFSx = GooseFSx;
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
     * Get <p>评测集中推理结果作为模型的输出</p> 
     * @return InferredResultsAsModel <p>评测集中推理结果作为模型的输出</p>
     */
    public InferredResultsAsModel getInferredResultsAsModel() {
        return this.InferredResultsAsModel;
    }

    /**
     * Set <p>评测集中推理结果作为模型的输出</p>
     * @param InferredResultsAsModel <p>评测集中推理结果作为模型的输出</p>
     */
    public void setInferredResultsAsModel(InferredResultsAsModel InferredResultsAsModel) {
        this.InferredResultsAsModel = InferredResultsAsModel;
    }

    /**
     * Get <p>指标复用的配置</p> 
     * @return MetricsReuseSpecs <p>指标复用的配置</p>
     */
    public MetricsReuseSpec [] getMetricsReuseSpecs() {
        return this.MetricsReuseSpecs;
    }

    /**
     * Set <p>指标复用的配置</p>
     * @param MetricsReuseSpecs <p>指标复用的配置</p>
     */
    public void setMetricsReuseSpecs(MetricsReuseSpec [] MetricsReuseSpecs) {
        this.MetricsReuseSpecs = MetricsReuseSpecs;
    }

    /**
     * Get <p>推理服务的镜像</p> 
     * @return ModelServiceImageInfo <p>推理服务的镜像</p>
     */
    public ImageInfo getModelServiceImageInfo() {
        return this.ModelServiceImageInfo;
    }

    /**
     * Set <p>推理服务的镜像</p>
     * @param ModelServiceImageInfo <p>推理服务的镜像</p>
     */
    public void setModelServiceImageInfo(ImageInfo ModelServiceImageInfo) {
        this.ModelServiceImageInfo = ModelServiceImageInfo;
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
     * Get 本模型在本次评测中关联的基线标准 ID；填写时校验基线是否存在 
     * @return BaselineIdList 本模型在本次评测中关联的基线标准 ID；填写时校验基线是否存在
     */
    public String [] getBaselineIdList() {
        return this.BaselineIdList;
    }

    /**
     * Set 本模型在本次评测中关联的基线标准 ID；填写时校验基线是否存在
     * @param BaselineIdList 本模型在本次评测中关联的基线标准 ID；填写时校验基线是否存在
     */
    public void setBaselineIdList(String [] BaselineIdList) {
        this.BaselineIdList = BaselineIdList;
    }

    /**
     * Get 供应商名称；MANAGED 模式可不传，由后端从配置覆盖 
     * @return SupplierName 供应商名称；MANAGED 模式可不传，由后端从配置覆盖
     */
    public String getSupplierName() {
        return this.SupplierName;
    }

    /**
     * Set 供应商名称；MANAGED 模式可不传，由后端从配置覆盖
     * @param SupplierName 供应商名称；MANAGED 模式可不传，由后端从配置覆盖
     */
    public void setSupplierName(String SupplierName) {
        this.SupplierName = SupplierName;
    }

    /**
     * Get GooseFSx 客户端集群 ID；PublicDataSource 底层为 GooseFSx 时填写，与训练保持一致 
     * @return GooseFSxClientClusterId GooseFSx 客户端集群 ID；PublicDataSource 底层为 GooseFSx 时填写，与训练保持一致
     */
    public String getGooseFSxClientClusterId() {
        return this.GooseFSxClientClusterId;
    }

    /**
     * Set GooseFSx 客户端集群 ID；PublicDataSource 底层为 GooseFSx 时填写，与训练保持一致
     * @param GooseFSxClientClusterId GooseFSx 客户端集群 ID；PublicDataSource 底层为 GooseFSx 时填写，与训练保持一致
     */
    public void setGooseFSxClientClusterId(String GooseFSxClientClusterId) {
        this.GooseFSxClientClusterId = GooseFSxClientClusterId;
    }

    /**
     * Get 模型版本；历史数据和非页面调用允许为空 
     * @return Version 模型版本；历史数据和非页面调用允许为空
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set 模型版本；历史数据和非页面调用允许为空
     * @param Version 模型版本；历史数据和非页面调用允许为空
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get 模型卡型；历史数据和非页面调用允许为空 
     * @return GPUType 模型卡型；历史数据和非页面调用允许为空
     */
    public String getGPUType() {
        return this.GPUType;
    }

    /**
     * Set 模型卡型；历史数据和非页面调用允许为空
     * @param GPUType 模型卡型；历史数据和非页面调用允许为空
     */
    public void setGPUType(String GPUType) {
        this.GPUType = GPUType;
    }

    /**
     * Get 模型信息来源；空字符串兼容历史调用；MANAGED 仅支持效果评测和性能评测 
     * @return ModelSource 模型信息来源；空字符串兼容历史调用；MANAGED 仅支持效果评测和性能评测
     */
    public String getModelSource() {
        return this.ModelSource;
    }

    /**
     * Set 模型信息来源；空字符串兼容历史调用；MANAGED 仅支持效果评测和性能评测
     * @param ModelSource 模型信息来源；空字符串兼容历史调用；MANAGED 仅支持效果评测和性能评测
     */
    public void setModelSource(String ModelSource) {
        this.ModelSource = ModelSource;
    }

    /**
     * Get 配置管理中的模型 ID；MANAGED 时与 SupplierId 同时必填 
     * @return EvaluationModelInfoId 配置管理中的模型 ID；MANAGED 时与 SupplierId 同时必填
     */
    public String getEvaluationModelInfoId() {
        return this.EvaluationModelInfoId;
    }

    /**
     * Set 配置管理中的模型 ID；MANAGED 时与 SupplierId 同时必填
     * @param EvaluationModelInfoId 配置管理中的模型 ID；MANAGED 时与 SupplierId 同时必填
     */
    public void setEvaluationModelInfoId(String EvaluationModelInfoId) {
        this.EvaluationModelInfoId = EvaluationModelInfoId;
    }

    /**
     * Get 配置管理中的供应商 ID；MANAGED 时与 EvaluationModelInfoId 同时必填 MANAGED 模式下，后端使用配置覆盖 Name、Version、GPUType、SupplierName 和 ThirdPartyAPIInfo 
     * @return SupplierId 配置管理中的供应商 ID；MANAGED 时与 EvaluationModelInfoId 同时必填 MANAGED 模式下，后端使用配置覆盖 Name、Version、GPUType、SupplierName 和 ThirdPartyAPIInfo
     */
    public String getSupplierId() {
        return this.SupplierId;
    }

    /**
     * Set 配置管理中的供应商 ID；MANAGED 时与 EvaluationModelInfoId 同时必填 MANAGED 模式下，后端使用配置覆盖 Name、Version、GPUType、SupplierName 和 ThirdPartyAPIInfo
     * @param SupplierId 配置管理中的供应商 ID；MANAGED 时与 EvaluationModelInfoId 同时必填 MANAGED 模式下，后端使用配置覆盖 Name、Version、GPUType、SupplierName 和 ThirdPartyAPIInfo
     */
    public void setSupplierId(String SupplierId) {
        this.SupplierId = SupplierId;
    }

    public EvalModel() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvalModel(EvalModel source) {
        if (source.ModelCFSConfig != null) {
            this.ModelCFSConfig = new SimpleCFSConfig(source.ModelCFSConfig);
        }
        if (source.PublicAlgo != null) {
            this.PublicAlgo = new PublicAlgo(source.PublicAlgo);
        }
        if (source.InferParam != null) {
            this.InferParam = new String(source.InferParam);
        }
        if (source.ModelServiceCommand != null) {
            this.ModelServiceCommand = new String(source.ModelServiceCommand);
        }
        if (source.ModelServiceEnvs != null) {
            this.ModelServiceEnvs = new EvaluationModelServiceEnv[source.ModelServiceEnvs.length];
            for (int i = 0; i < source.ModelServiceEnvs.length; i++) {
                this.ModelServiceEnvs[i] = new EvaluationModelServiceEnv(source.ModelServiceEnvs[i]);
            }
        }
        if (source.EvaluationFrameworkEnvs != null) {
            this.EvaluationFrameworkEnvs = new EvaluationFrameworkEnv[source.EvaluationFrameworkEnvs.length];
            for (int i = 0; i < source.EvaluationFrameworkEnvs.length; i++) {
                this.EvaluationFrameworkEnvs[i] = new EvaluationFrameworkEnv(source.EvaluationFrameworkEnvs[i]);
            }
        }
        if (source.SystemPrompt != null) {
            this.SystemPrompt = new String(source.SystemPrompt);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ModelServiceAPIInfo != null) {
            this.ModelServiceAPIInfo = new ModelServiceAPIInfo(source.ModelServiceAPIInfo);
        }
        if (source.ThirdPartyAPIInfo != null) {
            this.ThirdPartyAPIInfo = new ThirdPartyAPIInfo(source.ThirdPartyAPIInfo);
        }
        if (source.PublicDataSource != null) {
            this.PublicDataSource = new PublicDataSourceFS(source.PublicDataSource);
        }
        if (source.GooseFSx != null) {
            this.GooseFSx = new GooseFSx(source.GooseFSx);
        }
        if (source.CosPathInfo != null) {
            this.CosPathInfo = new CosPathInfo(source.CosPathInfo);
        }
        if (source.InferredResultsAsModel != null) {
            this.InferredResultsAsModel = new InferredResultsAsModel(source.InferredResultsAsModel);
        }
        if (source.MetricsReuseSpecs != null) {
            this.MetricsReuseSpecs = new MetricsReuseSpec[source.MetricsReuseSpecs.length];
            for (int i = 0; i < source.MetricsReuseSpecs.length; i++) {
                this.MetricsReuseSpecs[i] = new MetricsReuseSpec(source.MetricsReuseSpecs[i]);
            }
        }
        if (source.ModelServiceImageInfo != null) {
            this.ModelServiceImageInfo = new ImageInfo(source.ModelServiceImageInfo);
        }
        if (source.GooseFSSource != null) {
            this.GooseFSSource = new GooseFS(source.GooseFSSource);
        }
        if (source.BaselineIdList != null) {
            this.BaselineIdList = new String[source.BaselineIdList.length];
            for (int i = 0; i < source.BaselineIdList.length; i++) {
                this.BaselineIdList[i] = new String(source.BaselineIdList[i]);
            }
        }
        if (source.SupplierName != null) {
            this.SupplierName = new String(source.SupplierName);
        }
        if (source.GooseFSxClientClusterId != null) {
            this.GooseFSxClientClusterId = new String(source.GooseFSxClientClusterId);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.GPUType != null) {
            this.GPUType = new String(source.GPUType);
        }
        if (source.ModelSource != null) {
            this.ModelSource = new String(source.ModelSource);
        }
        if (source.EvaluationModelInfoId != null) {
            this.EvaluationModelInfoId = new String(source.EvaluationModelInfoId);
        }
        if (source.SupplierId != null) {
            this.SupplierId = new String(source.SupplierId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "ModelCFSConfig.", this.ModelCFSConfig);
        this.setParamObj(map, prefix + "PublicAlgo.", this.PublicAlgo);
        this.setParamSimple(map, prefix + "InferParam", this.InferParam);
        this.setParamSimple(map, prefix + "ModelServiceCommand", this.ModelServiceCommand);
        this.setParamArrayObj(map, prefix + "ModelServiceEnvs.", this.ModelServiceEnvs);
        this.setParamArrayObj(map, prefix + "EvaluationFrameworkEnvs.", this.EvaluationFrameworkEnvs);
        this.setParamSimple(map, prefix + "SystemPrompt", this.SystemPrompt);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamObj(map, prefix + "ModelServiceAPIInfo.", this.ModelServiceAPIInfo);
        this.setParamObj(map, prefix + "ThirdPartyAPIInfo.", this.ThirdPartyAPIInfo);
        this.setParamObj(map, prefix + "PublicDataSource.", this.PublicDataSource);
        this.setParamObj(map, prefix + "GooseFSx.", this.GooseFSx);
        this.setParamObj(map, prefix + "CosPathInfo.", this.CosPathInfo);
        this.setParamObj(map, prefix + "InferredResultsAsModel.", this.InferredResultsAsModel);
        this.setParamArrayObj(map, prefix + "MetricsReuseSpecs.", this.MetricsReuseSpecs);
        this.setParamObj(map, prefix + "ModelServiceImageInfo.", this.ModelServiceImageInfo);
        this.setParamObj(map, prefix + "GooseFSSource.", this.GooseFSSource);
        this.setParamArraySimple(map, prefix + "BaselineIdList.", this.BaselineIdList);
        this.setParamSimple(map, prefix + "SupplierName", this.SupplierName);
        this.setParamSimple(map, prefix + "GooseFSxClientClusterId", this.GooseFSxClientClusterId);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "GPUType", this.GPUType);
        this.setParamSimple(map, prefix + "ModelSource", this.ModelSource);
        this.setParamSimple(map, prefix + "EvaluationModelInfoId", this.EvaluationModelInfoId);
        this.setParamSimple(map, prefix + "SupplierId", this.SupplierId);

    }
}

