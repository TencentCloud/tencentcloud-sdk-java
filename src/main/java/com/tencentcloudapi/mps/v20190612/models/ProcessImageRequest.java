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
package com.tencentcloudapi.mps.v20190612.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ProcessImageRequest extends AbstractModel {

    /**
    * <p>图片处理的文件输入信息。</p>
    */
    @SerializedName("InputInfo")
    @Expose
    private MediaInputInfo InputInfo;

    /**
    * <p>图片处理输出文件的目标存储。不填则继承 InputInfo 中的存储位置。</p>
    */
    @SerializedName("OutputStorage")
    @Expose
    private TaskOutputStorage OutputStorage;

    /**
    * <p>图片处理生成的文件输出的路径。如果不填表示与 InputInfo 中文件所在的目录一致。如果是目录，如<code>/image/201907/</code>，表示继承原文件名输出到该目录。</p>
    */
    @SerializedName("OutputDir")
    @Expose
    private String OutputDir;

    /**
    * <p>输出路径，可以为相对路径或者绝对路径。<br>若需定义输出路径，路径需以<code>.{format}</code>结尾。变量名请参考 <a href="https://cloud.tencent.com/document/product/862/37039">文件名变量说明</a>。<br>相对路径示例：</p><li>文件名_{变量名}.{format}</li><li>文件名.{format}</li>绝对路径示例：<li>/自定义路径/文件名_{变量名}.{format}</li>如果不填，则默认为相对路径：{inputName}.{format}。
    */
    @SerializedName("OutputPath")
    @Expose
    private String OutputPath;

    /**
    * <p>图片处理模板唯一标识。<br>图片模板功能内测中，如需使用请提交工单申请。</p>
    */
    @SerializedName("Definition")
    @Expose
    private Long Definition;

    /**
    * <p>资源ID，需要保证对应资源是开启状态。默认为账号主资源ID。</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>图片处理参数。</p>
    */
    @SerializedName("ImageTask")
    @Expose
    private ImageTaskInput ImageTask;

    /**
    * <p>图片处理编排场景 ID。</p><ul><li>30000：文字水印擦除</li><li>30010：图片扩展</li><li>30100：换装场景</li><li>30030：印花提取</li><li>30040：图片修复</li></ul>
    */
    @SerializedName("ScheduleId")
    @Expose
    private Long ScheduleId;

    /**
    * <p>图片处理附加参数。</p>
    */
    @SerializedName("AddOnParameter")
    @Expose
    private AddOnParameter AddOnParameter;

    /**
    * <p>任务的事件通知信息，不填代表不获取事件通知。</p><ul><li>当前仅支持 URL 形式回调。</li></ul>
    */
    @SerializedName("TaskNotifyConfig")
    @Expose
    private TaskNotifyConfig TaskNotifyConfig;

    /**
    * <p>图片处理拓展参数。</p>
    */
    @SerializedName("StdExtInfo")
    @Expose
    private String StdExtInfo;

    /**
     * Get <p>图片处理的文件输入信息。</p> 
     * @return InputInfo <p>图片处理的文件输入信息。</p>
     */
    public MediaInputInfo getInputInfo() {
        return this.InputInfo;
    }

    /**
     * Set <p>图片处理的文件输入信息。</p>
     * @param InputInfo <p>图片处理的文件输入信息。</p>
     */
    public void setInputInfo(MediaInputInfo InputInfo) {
        this.InputInfo = InputInfo;
    }

    /**
     * Get <p>图片处理输出文件的目标存储。不填则继承 InputInfo 中的存储位置。</p> 
     * @return OutputStorage <p>图片处理输出文件的目标存储。不填则继承 InputInfo 中的存储位置。</p>
     */
    public TaskOutputStorage getOutputStorage() {
        return this.OutputStorage;
    }

    /**
     * Set <p>图片处理输出文件的目标存储。不填则继承 InputInfo 中的存储位置。</p>
     * @param OutputStorage <p>图片处理输出文件的目标存储。不填则继承 InputInfo 中的存储位置。</p>
     */
    public void setOutputStorage(TaskOutputStorage OutputStorage) {
        this.OutputStorage = OutputStorage;
    }

    /**
     * Get <p>图片处理生成的文件输出的路径。如果不填表示与 InputInfo 中文件所在的目录一致。如果是目录，如<code>/image/201907/</code>，表示继承原文件名输出到该目录。</p> 
     * @return OutputDir <p>图片处理生成的文件输出的路径。如果不填表示与 InputInfo 中文件所在的目录一致。如果是目录，如<code>/image/201907/</code>，表示继承原文件名输出到该目录。</p>
     */
    public String getOutputDir() {
        return this.OutputDir;
    }

    /**
     * Set <p>图片处理生成的文件输出的路径。如果不填表示与 InputInfo 中文件所在的目录一致。如果是目录，如<code>/image/201907/</code>，表示继承原文件名输出到该目录。</p>
     * @param OutputDir <p>图片处理生成的文件输出的路径。如果不填表示与 InputInfo 中文件所在的目录一致。如果是目录，如<code>/image/201907/</code>，表示继承原文件名输出到该目录。</p>
     */
    public void setOutputDir(String OutputDir) {
        this.OutputDir = OutputDir;
    }

    /**
     * Get <p>输出路径，可以为相对路径或者绝对路径。<br>若需定义输出路径，路径需以<code>.{format}</code>结尾。变量名请参考 <a href="https://cloud.tencent.com/document/product/862/37039">文件名变量说明</a>。<br>相对路径示例：</p><li>文件名_{变量名}.{format}</li><li>文件名.{format}</li>绝对路径示例：<li>/自定义路径/文件名_{变量名}.{format}</li>如果不填，则默认为相对路径：{inputName}.{format}。 
     * @return OutputPath <p>输出路径，可以为相对路径或者绝对路径。<br>若需定义输出路径，路径需以<code>.{format}</code>结尾。变量名请参考 <a href="https://cloud.tencent.com/document/product/862/37039">文件名变量说明</a>。<br>相对路径示例：</p><li>文件名_{变量名}.{format}</li><li>文件名.{format}</li>绝对路径示例：<li>/自定义路径/文件名_{变量名}.{format}</li>如果不填，则默认为相对路径：{inputName}.{format}。
     */
    public String getOutputPath() {
        return this.OutputPath;
    }

    /**
     * Set <p>输出路径，可以为相对路径或者绝对路径。<br>若需定义输出路径，路径需以<code>.{format}</code>结尾。变量名请参考 <a href="https://cloud.tencent.com/document/product/862/37039">文件名变量说明</a>。<br>相对路径示例：</p><li>文件名_{变量名}.{format}</li><li>文件名.{format}</li>绝对路径示例：<li>/自定义路径/文件名_{变量名}.{format}</li>如果不填，则默认为相对路径：{inputName}.{format}。
     * @param OutputPath <p>输出路径，可以为相对路径或者绝对路径。<br>若需定义输出路径，路径需以<code>.{format}</code>结尾。变量名请参考 <a href="https://cloud.tencent.com/document/product/862/37039">文件名变量说明</a>。<br>相对路径示例：</p><li>文件名_{变量名}.{format}</li><li>文件名.{format}</li>绝对路径示例：<li>/自定义路径/文件名_{变量名}.{format}</li>如果不填，则默认为相对路径：{inputName}.{format}。
     */
    public void setOutputPath(String OutputPath) {
        this.OutputPath = OutputPath;
    }

    /**
     * Get <p>图片处理模板唯一标识。<br>图片模板功能内测中，如需使用请提交工单申请。</p> 
     * @return Definition <p>图片处理模板唯一标识。<br>图片模板功能内测中，如需使用请提交工单申请。</p>
     */
    public Long getDefinition() {
        return this.Definition;
    }

    /**
     * Set <p>图片处理模板唯一标识。<br>图片模板功能内测中，如需使用请提交工单申请。</p>
     * @param Definition <p>图片处理模板唯一标识。<br>图片模板功能内测中，如需使用请提交工单申请。</p>
     */
    public void setDefinition(Long Definition) {
        this.Definition = Definition;
    }

    /**
     * Get <p>资源ID，需要保证对应资源是开启状态。默认为账号主资源ID。</p> 
     * @return ResourceId <p>资源ID，需要保证对应资源是开启状态。默认为账号主资源ID。</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>资源ID，需要保证对应资源是开启状态。默认为账号主资源ID。</p>
     * @param ResourceId <p>资源ID，需要保证对应资源是开启状态。默认为账号主资源ID。</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>图片处理参数。</p> 
     * @return ImageTask <p>图片处理参数。</p>
     */
    public ImageTaskInput getImageTask() {
        return this.ImageTask;
    }

    /**
     * Set <p>图片处理参数。</p>
     * @param ImageTask <p>图片处理参数。</p>
     */
    public void setImageTask(ImageTaskInput ImageTask) {
        this.ImageTask = ImageTask;
    }

    /**
     * Get <p>图片处理编排场景 ID。</p><ul><li>30000：文字水印擦除</li><li>30010：图片扩展</li><li>30100：换装场景</li><li>30030：印花提取</li><li>30040：图片修复</li></ul> 
     * @return ScheduleId <p>图片处理编排场景 ID。</p><ul><li>30000：文字水印擦除</li><li>30010：图片扩展</li><li>30100：换装场景</li><li>30030：印花提取</li><li>30040：图片修复</li></ul>
     */
    public Long getScheduleId() {
        return this.ScheduleId;
    }

    /**
     * Set <p>图片处理编排场景 ID。</p><ul><li>30000：文字水印擦除</li><li>30010：图片扩展</li><li>30100：换装场景</li><li>30030：印花提取</li><li>30040：图片修复</li></ul>
     * @param ScheduleId <p>图片处理编排场景 ID。</p><ul><li>30000：文字水印擦除</li><li>30010：图片扩展</li><li>30100：换装场景</li><li>30030：印花提取</li><li>30040：图片修复</li></ul>
     */
    public void setScheduleId(Long ScheduleId) {
        this.ScheduleId = ScheduleId;
    }

    /**
     * Get <p>图片处理附加参数。</p> 
     * @return AddOnParameter <p>图片处理附加参数。</p>
     */
    public AddOnParameter getAddOnParameter() {
        return this.AddOnParameter;
    }

    /**
     * Set <p>图片处理附加参数。</p>
     * @param AddOnParameter <p>图片处理附加参数。</p>
     */
    public void setAddOnParameter(AddOnParameter AddOnParameter) {
        this.AddOnParameter = AddOnParameter;
    }

    /**
     * Get <p>任务的事件通知信息，不填代表不获取事件通知。</p><ul><li>当前仅支持 URL 形式回调。</li></ul> 
     * @return TaskNotifyConfig <p>任务的事件通知信息，不填代表不获取事件通知。</p><ul><li>当前仅支持 URL 形式回调。</li></ul>
     */
    public TaskNotifyConfig getTaskNotifyConfig() {
        return this.TaskNotifyConfig;
    }

    /**
     * Set <p>任务的事件通知信息，不填代表不获取事件通知。</p><ul><li>当前仅支持 URL 形式回调。</li></ul>
     * @param TaskNotifyConfig <p>任务的事件通知信息，不填代表不获取事件通知。</p><ul><li>当前仅支持 URL 形式回调。</li></ul>
     */
    public void setTaskNotifyConfig(TaskNotifyConfig TaskNotifyConfig) {
        this.TaskNotifyConfig = TaskNotifyConfig;
    }

    /**
     * Get <p>图片处理拓展参数。</p> 
     * @return StdExtInfo <p>图片处理拓展参数。</p>
     */
    public String getStdExtInfo() {
        return this.StdExtInfo;
    }

    /**
     * Set <p>图片处理拓展参数。</p>
     * @param StdExtInfo <p>图片处理拓展参数。</p>
     */
    public void setStdExtInfo(String StdExtInfo) {
        this.StdExtInfo = StdExtInfo;
    }

    public ProcessImageRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProcessImageRequest(ProcessImageRequest source) {
        if (source.InputInfo != null) {
            this.InputInfo = new MediaInputInfo(source.InputInfo);
        }
        if (source.OutputStorage != null) {
            this.OutputStorage = new TaskOutputStorage(source.OutputStorage);
        }
        if (source.OutputDir != null) {
            this.OutputDir = new String(source.OutputDir);
        }
        if (source.OutputPath != null) {
            this.OutputPath = new String(source.OutputPath);
        }
        if (source.Definition != null) {
            this.Definition = new Long(source.Definition);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ImageTask != null) {
            this.ImageTask = new ImageTaskInput(source.ImageTask);
        }
        if (source.ScheduleId != null) {
            this.ScheduleId = new Long(source.ScheduleId);
        }
        if (source.AddOnParameter != null) {
            this.AddOnParameter = new AddOnParameter(source.AddOnParameter);
        }
        if (source.TaskNotifyConfig != null) {
            this.TaskNotifyConfig = new TaskNotifyConfig(source.TaskNotifyConfig);
        }
        if (source.StdExtInfo != null) {
            this.StdExtInfo = new String(source.StdExtInfo);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "InputInfo.", this.InputInfo);
        this.setParamObj(map, prefix + "OutputStorage.", this.OutputStorage);
        this.setParamSimple(map, prefix + "OutputDir", this.OutputDir);
        this.setParamSimple(map, prefix + "OutputPath", this.OutputPath);
        this.setParamSimple(map, prefix + "Definition", this.Definition);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamObj(map, prefix + "ImageTask.", this.ImageTask);
        this.setParamSimple(map, prefix + "ScheduleId", this.ScheduleId);
        this.setParamObj(map, prefix + "AddOnParameter.", this.AddOnParameter);
        this.setParamObj(map, prefix + "TaskNotifyConfig.", this.TaskNotifyConfig);
        this.setParamSimple(map, prefix + "StdExtInfo", this.StdExtInfo);

    }
}

